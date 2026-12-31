/*  HEADER INFO
+  File NAME 	: qc.lms.controller.action.DmPdeQuotationController.java
+  PURPOSE		: 
+  CREATED BY	: 
+  CREATION DATE	: 
+  INITIAL VERSION : 1.0.0
+  **********************************************************************************************************************************
+  VERSION NO   UPDATED BY      	 UPDATED ON      REASON FOR CHANGE
+  1.0.0.1	    KAPIL MIDDHA		 23-APR-2019	 Save link is missing from PDE Maker/Author(Bug 66693).
+  1.0.0.2	    Sunny Pathak		 12-SEP-2019	 Changes for user details.
   1.0.0.3 	     Ravi			     02-Dec-2019	 code change for add viewmode flag  to load all masters
   1.0.0.4		Sunny Pathak		 20-Jul-2020	 DM PDE CR
   1.0.0.5		Sunny Pathak		 22-Sep-2020	 CR:- New screen added Dealer Invoice detail
   1.0.0.6		Sunny Pathak		 01-Mar-2021	 Dealer Invoice tab doesn't get blue color on selection.
   1.0.0.7		Himanshu			 06-May-2021	 Vro product scheme n sub scheme made dependent	
   1.0.0.8		Jagannath			 26-Aug-2021	 CR - Add new tab for dealer payment under pde section
   1.0.0.9		Ravi Shankar		 28-Dec-2023	 FORECLOSURE updating issue after change in penalty
  1.0.0.10	    Sanchi Agarwal		 29-Dec-2026	 RC, RM and Insurance details screen under DM PDE
+  **********************************************************************************************************************************
 */
package qc.lms.controller.action;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.Gson;

import qc.common.dto.MastersDTO;
import qc.common.dto.StaticInfoDTO;
import qc.common.model.bo.MastersBO;
import qc.common.model.bo.StaticInfoBO;
import qc.common.util.DMSCloudService;
import qc.common.util.FileTransferUtility;
import qc.dal.exception.DBConnectionException;
import qc.llm.dto.LLMSessionInformationDTO;
import qc.llm.util.LLMConstant;
import qc.llmhome.dto.ActivityInfoDTO;
import qc.llmhome.dto.ProspectListDTO;
import qc.llmhome.util.LLMHomeConstant;
import qc.lms.model.bo.DmPdeQuotationBO;
import qc.los.dto.LOSSessionInformationDTO;
import qc.los.dto.ObjectHandlingDTO;
import qc.los.dto.ScreenModeDTO;
import qc.los.model.bo.ObjectHandlingBO;
import qc.quotation.controller.action.QuotationWorkFlowAuth;
import qc.quotation.util.Constant;
import qc.sso.dto.UserInfoDTO;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Controller
public class DmPdeQuotationController extends QuotationWorkFlowAuth{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Autowired
	MastersBO mastersBO;
	@Autowired
	MastersDTO mastersDTO;
	@Autowired
	DmPdeQuotationBO dmPdeQuotationBO;
	
	
	
	Locale locale = new Locale("en","US");	
	
	ResourceBundle resource = ResourceBundle.getBundle("resourceProperties.quotationConstants", locale);	
	ResourceBundle llmConstants = ResourceBundle.getBundle("resourceProperties.llmConstants", locale);
	ResourceBundle llmHomeConstants = ResourceBundle.getBundle("resourceProperties.llmHomeConstants", locale);
	ResourceBundle resourcelos = ResourceBundle.getBundle("resourceProperties.losConstants", locale); //1.0.0.11
	String documentStorageType=resourcelos.getString("los.documentStorageType"); //1.0.0.11

	String entityId="";
	
	@RequestMapping("/displayDmPdeQuotation")
	public ModelAndView displayDmPdeQuotation(HttpServletRequest  request,HttpServletResponse  response) {
		try 
	    {		
			 super.doGet(request, response);
		     log.info("DmPdeQuotationController | displayDmPdeQuotation Start method");
		     Gson gson = new Gson();		
				
			HttpSession session = request.getSession();
	        ServletContext ctx=session.getServletContext();
	        HashMap dbConnectionMapQuotation = (HashMap)ctx.getAttribute("dbConnectionMapQUOTATION");
	        HashMap dbConnectionMapLos = (HashMap)ctx.getAttribute("dbConnectionMapLOS");
	        HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
	      //  String quotationId=(String)session.getAttribute("quotationId");
	        LOSSessionInformationDTO lOSSessionInformationDTO =(LOSSessionInformationDTO)session.getAttribute("losSessionInformationDTO");
			//String prospectId = lOSSessionInformationDTO.getProspectId();
	        LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));		
			UserInfoDTO uiv=new UserInfoDTO();
			uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();		 
			String userId = uiv.getUserId();
			
			ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));
			String authMode=activityInfo.getActivityMode();
			
			String mastersListStr="";
			String viewModeFlag="N";   // 1.0.0.3 start
			String screenId = ""; //1.0.0.4 add
			
			ScreenModeDTO screenModes=null;
			
			if(request.getAttribute("screenModes")!=null)
			{
			    screenModes = (ScreenModeDTO) request.getAttribute("screenModes");
			    
			    viewModeFlag=(String)screenModes.getViewMode();
			}
			// 1.0.0.3 end
			//1.0.0.4 add start
			if(request.getAttribute("screenId") != null){
				screenId = (String)request.getAttribute("screenId");
			}
			//1.0.0.4 add end
			
			HashMap mastersListMap=getAllMasters(userId,viewModeFlag,dbConnectionMapQuotation); // Get All Masters in HashMap 
			mastersListStr = gson.toJson(mastersListMap); 
			request.setAttribute("mastersListGson", mastersListStr);
			
			
			ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
			String dmId = prospectListDTO.getLoanDetailProspectId();
			
			HashMap dmPdeQuotationDtlsMap= dmPdeQuotationBO.getdmPdeQuotationDtls(dmId,authMode,userId, screenId, dbConnectionMapLMS);//1.0.0.4
			String dmPdeQuotationDtlsStr=gson.toJson(dmPdeQuotationDtlsMap);
			request.setAttribute("dmPdeQuotationDtlsStr", dmPdeQuotationDtlsStr);
			
			ScreenModeDTO screenModeDTO = new ScreenModeDTO();
			
			screenModeDTO = (ScreenModeDTO) request.getAttribute("screenModes");
			 screenModeDTO.setScreenName("FORECLOSURE DETAILS");
			 //change start of 1.0.0.1
			 screenModeDTO.setViewMode("N");
			 request.setAttribute("screenModes", screenModeDTO);
			//change end of 1.0.0.1
			 //1.0.0.9
			 StaticInfoBO staticInfoBo =new StaticInfoBO();
			 StaticInfoDTO staticInfoDTO =  staticInfoBo.getStaticInfo(lOSSessionInformationDTO.getProspectNo(),dbConnectionMapLos);						
			session.setAttribute("StaticInfo", staticInfoDTO);
			//1.0.0.9
		} 
        catch (Exception e) 
        {
        	e.printStackTrace();
        	log.error("DmPdeQuotationController | displayDmPdeQuotation |" + e.getMessage() + "| :-END");
		}	
		log.info("DmPdeQuotationController | displayDmPdeQuotation end method");
		return new ModelAndView("dmPdeQuotation", "command","message");
	}
	
	
	private HashMap getAllMasters(String UserId,String viewModeFlag, Map dbConnectionMapQuotation) throws DBConnectionException
	{
		HashMap returnMap=new HashMap();
		
		mastersDTO.setMasterKey("LEASE FORECLOSURE METHOD");
		mastersDTO.setMasterInParam(viewModeFlag);	//1.0.0.3	
		Collection foreclosureMethodMasterMap=mastersBO.populateMasterMap(mastersDTO,"",dbConnectionMapQuotation);
		
		returnMap.put("foreclosureMethodMasterMap", foreclosureMethodMasterMap);
		//Add start by 1.0.0.2
		mastersDTO.setMasterKey(resource.getString(Constant.custEntityTypeMasterkey));
		mastersDTO.setMasterInParam(resource.getString(Constant.setMasterInParamBlank));	
		Collection custumerEntityTypeMaster=mastersBO.populateMasterLOSMap(mastersDTO,dbConnectionMapQuotation);
		returnMap.put("custumerEntityTypeMaster", custumerEntityTypeMaster);
		// add end by 1.0.0.2
		return returnMap;
		
	}
	
	
	@RequestMapping("/saveDmPdeQuotationDetail")
	public void saveDmPdeQuotationDetail(HttpServletRequest  request,HttpServletResponse  response) throws IOException, ServletException {
		
		
		
			 super.doGet(request, response);
		log.info("DmPdeQuotationController | saveDmPdeQuotationDetail() | :- START");
		HttpSession session = request.getSession();
		ServletContext ctx=session.getServletContext();
		try {
			Gson gson = new Gson();		
			 HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
		        LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));		
				UserInfoDTO uiv=new UserInfoDTO();
				uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();		 
				String userId = uiv.getUserId();
				String USER_DTLS=request.getParameter("USER_DTLS"); // added by 1.0.0.2
				String dealerDtl = request.getParameter("DEALER_DTLS") != null ?request.getParameter("DEALER_DTLS") : "";
				ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
				String dmId = prospectListDTO.getLoanDetailProspectId();
				
				HashMap returnMap=null;
				HashMap returnSaveMap= new HashMap();
				ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));
				
				
				  String authMode=activityInfo.getActivityMode();
				  String authStatus="";
				  String screenId = "";
				  if(authMode.equalsIgnoreCase("M"))
				 {
					 authStatus="P";
				 }
				 else
				 {
					 authStatus= request.getParameter("authStatus");
				 }
				//1.0.0.4 add start
				if(request.getAttribute("screenId") != null){
					screenId = (String)request.getAttribute("screenId");
				}
				//1.0.0.4 add end
				  
				  
				returnSaveMap=(HashMap)dmPdeQuotationBO.savedmPdeQuotationDtls(dmId, authMode, authStatus,request.getParameter("fcMethodId"),request.getParameter("discPer"),request.getParameter("penaltyStr"),request.getParameter("authRemarks"), userId, USER_DTLS,dealerDtl,screenId, dbConnectionMapLMS); // parameter added for user dtls by 1.0.0.2
				
				
				String returnSaveMapStr=gson.toJson(returnSaveMap);
			
			log.info("DmPdeQuotationController | saveDmPdeQuotationDetail() | :- value " );
			PrintWriter out = response.getWriter();
			out.println(returnSaveMapStr);
			out.flush();
			out.close();
		} catch (Exception e) {
			e.printStackTrace();
			log.error("DmPdeQuotationController | saveDmPdeQuotationDetail |" + e.getMessage() + "| :-END");
		} finally {
			session = null;
		}
		log.info("DmPdeQuotationController | saveDmPdeQuotationDetail() | :- END");
	}
	
	// 1.0.0.4 start
	@RequestMapping("/displayVroAssetDetails")
	public ModelAndView displayVroAssetDetails(HttpServletRequest  request,HttpServletResponse  response) {
		try 
	    {		
			 super.doGet(request, response);
		     log.info("DmPdeQuotationController | displayVroAssetDetails Start method");
		     Gson gson = new Gson();		
				
			HttpSession session = request.getSession();
	        ServletContext ctx=session.getServletContext();
	        HashMap dbConnectionMapQuotation = (HashMap)ctx.getAttribute("dbConnectionMapQUOTATION");
	        HashMap dbConnectionMapLos = (HashMap)ctx.getAttribute("dbConnectionMapLOS");
	        HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
	      //  String quotationId=(String)session.getAttribute("quotationId");
	        LOSSessionInformationDTO lOSSessionInformationDTO =(LOSSessionInformationDTO)session.getAttribute("losSessionInformationDTO");
			//String prospectId = lOSSessionInformationDTO.getProspectId();
	        LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));		
			UserInfoDTO uiv=new UserInfoDTO();
			uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();		 
			String userId = uiv.getUserId();
			
			ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));
			String authMode=activityInfo.getActivityMode();
			//add by 1.0.0.7
			String entityId=session.getAttribute("entityId").toString();
			String quotationID="";
			quotationID=lOSSessionInformationDTO.getProspectId();
			//end by 1.0.0.7
			String mastersListStr="";
			String viewModeFlag="N";   // 1.0.0.3 start
			String screenId ="";//1.0.0.4 add
			
			ScreenModeDTO screenModes=null;
			
			if(request.getAttribute("screenModes")!=null)
			{
			    screenModes = (ScreenModeDTO) request.getAttribute("screenModes");
			    
			    viewModeFlag=(String)screenModes.getViewMode();
			} // 1.0.0.3 end
			HashMap mastersListMap=new HashMap();
			
			mastersDTO.setMasterKey(resource.getString(Constant.custEntityTypeMasterkey));
			mastersDTO.setMasterInParam(resource.getString(Constant.setMasterInParamBlank));	
			Collection custumerEntityTypeMaster=mastersBO.populateMasterLOSMap(mastersDTO,dbConnectionMapQuotation);
			mastersListMap.put("custumerEntityTypeMaster", custumerEntityTypeMaster);
			
			mastersDTO.setMasterKey(resource.getString(Constant.executionBranch));
			mastersDTO.setMasterInParam(viewModeFlag!=null?viewModeFlag:"N");   // 1.0.0.5
			Collection executionBranchMaster=mastersBO.populateMasterMap(mastersDTO,"",dbConnectionMapQuotation);
			mastersListMap.put("executionBranchMaster", executionBranchMaster);
			
			mastersDTO.setMasterKey(resource.getString(Constant.userProduct));
			//mastersDTO.setMasterInParam(viewModeFlag!=null?viewModeFlag:"N");//comented by 1.0.0.7
			mastersDTO.setMasterInParam(quotationID+","+(viewModeFlag!=null?viewModeFlag:"N")); //add by 1.0.0.7
			Collection productSchemeMaster=mastersBO.populateMasterMap(mastersDTO,"",dbConnectionMapQuotation);
			mastersListMap.put("productSchemeMaster", productSchemeMaster);
			
			mastersDTO.setMasterKey(resource.getString(Constant.userProductScheme));
			//mastersDTO.setMasterInParam(viewModeFlag!=null?viewModeFlag:"N");//comented by 1.0.0.7
			mastersDTO.setMasterInParam(quotationID+","+(viewModeFlag!=null?viewModeFlag:"N"));//add by 1.0.0.7
			Collection productSubSchemeMaster=mastersBO.populateMasterMap(mastersDTO,"",dbConnectionMapQuotation);
			mastersListMap.put("productSubSchemeMaster", productSubSchemeMaster);
			
			//LEASE REPAYMENT MODE
			mastersDTO.setMasterKey("LEASE REPAYMENT MODE");
			mastersDTO.setMasterInParam(viewModeFlag!=null?viewModeFlag:"N");  
			Collection repaymentModeMaster=mastersBO.populateMasterMap(mastersDTO,"",dbConnectionMapQuotation);
			mastersListMap.put("repaymentModeMaster", repaymentModeMaster);
			
			mastersListStr = gson.toJson(mastersListMap); 
			request.setAttribute("mastersListGson", mastersListStr);
			
			//1.0.0.4 add start
			if(request.getAttribute("screenId") != null){
				screenId = (String)request.getAttribute("screenId");
			}
			//1.0.0.4 add end
			
			ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
			String dmId = prospectListDTO.getLoanDetailProspectId();
			
			HashMap dmPdeQuotationDtlsMap= dmPdeQuotationBO.getdmPdeQuotationDtls(dmId,authMode,userId,screenId, dbConnectionMapLMS);
			String dmPdeQuotationDtlsStr=gson.toJson(dmPdeQuotationDtlsMap);
			request.setAttribute("dmPdeQuotationDtlsStr", dmPdeQuotationDtlsStr);
			
			ScreenModeDTO screenModeDTO = new ScreenModeDTO();
			
			screenModeDTO = (ScreenModeDTO) request.getAttribute("screenModes");
			 screenModeDTO.setScreenName("VRO AND ASSET DETAILS");
			 //change start of 1.0.0.1
			 screenModeDTO.setViewMode("N");
			 request.setAttribute("screenModes", screenModeDTO);
			//change end of 1.0.0.1
		} 
        catch (Exception e) 
        {
        	e.printStackTrace();
        	log.error("DmPdeQuotationController | displayVroAssetDetails |" + e.getMessage() + "| :-END");
		}	
		log.info("DmPdeQuotationController | displayVroAssetDetails end method");
		return new ModelAndView("dmPdeVroAsset", "command","message");
	}
	//1.0.0.4 end
	
	//1.0.0.5 add start
	@RequestMapping("/displayPdeDealerInvoice")
	public ModelAndView displayPdeDealerInvoice(HttpServletRequest  request,HttpServletResponse  response) {
		try 
	    {		
			 super.doGet(request, response);
		     log.info("DmPdeQuotationController | displayPdeDealerInvoice Start method");
		     Gson gson = new Gson();		
				
			HttpSession session = request.getSession();
			
	        ServletContext ctx=session.getServletContext();
	        HashMap dbConnectionMapQuotation = (HashMap)ctx.getAttribute("dbConnectionMapQUOTATION");
	        HashMap dbConnectionMapLos = (HashMap)ctx.getAttribute("dbConnectionMapLOS");
	        HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
	      //  String quotationId=(String)session.getAttribute("quotationId");
	        LOSSessionInformationDTO lOSSessionInformationDTO =(LOSSessionInformationDTO)session.getAttribute("losSessionInformationDTO");
			String prospectId = lOSSessionInformationDTO.getProspectId();
			request.setAttribute("dmId", prospectId);
	        LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));		
			UserInfoDTO uiv=new UserInfoDTO();
			uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();		 
			String userId = uiv.getUserId();
			
			ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));
			String authMode=activityInfo.getActivityMode();
			ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
			
			String mastersListStr="";
			String viewModeFlag="N";   
			String screenId ="";
			
			ScreenModeDTO screenModes=null;
			
			if(request.getAttribute("screenModes")!=null)
			{
			    screenModes = (ScreenModeDTO) request.getAttribute("screenModes");
			    
			    viewModeFlag=(String)screenModes.getViewMode();
			}
			
			if(request.getAttribute("screenId") != null){
				screenId = (String)request.getAttribute("screenId");
			}
			
			StaticInfoBO staticInfoBO = new StaticInfoBO();
			StaticInfoDTO staticInfoDTO = new StaticInfoDTO();
			staticInfoDTO =  staticInfoBO.getStaticInfo(prospectListDTO.getProspectNo(),dbConnectionMapLos);
			if(session.getAttribute("StaticInfo") != null) {
				session.removeAttribute("StaticInfo");
			}
			session.setAttribute("StaticInfo", staticInfoDTO);
			
			HashMap mastersListMap=new HashMap();
			mastersDTO.setMasterKey("INVOICE TYPE");
			mastersDTO.setMasterInParam(viewModeFlag);
			
			Collection invoiceTypeMaster=mastersBO.populateMasterMap(mastersDTO,userId ,dbConnectionMapLos);
			mastersListMap.put("INVOICE_TYPE_MASTER", invoiceTypeMaster);
			
			String masterListStr = gson.toJson(mastersListMap);
			request.setAttribute("mastersListGson", masterListStr);
			
			HashMap dealerInvDtl = dmPdeQuotationBO.getDealerInvDtls(prospectListDTO.getLoanDetailProspectId(), userId, screenId,authMode, dbConnectionMapQuotation);
			log.debug("staticInfo =>"+session.getAttribute("StaticInfo"));
			if(dealerInvDtl != null) {
				request.setAttribute("dealerInvDtl", gson.toJson(dealerInvDtl));
			}
			
			ScreenModeDTO screenModeDTO = new ScreenModeDTO();
			
			screenModeDTO = (ScreenModeDTO) request.getAttribute("screenModes");
			 screenModeDTO.setScreenName("DEALER INVOICES DETAILS");//changes for 1.0.0.6
			 screenModeDTO.setViewMode("N");
			 request.setAttribute("screenModes", screenModeDTO);
		} 
        catch (Exception e) 
        {
        	e.printStackTrace();
        	log.error("DmPdeQuotationController | displayPdeDealerInvoice |" + e.getMessage() + "| :-END");
		}	
		log.info("DmPdeQuotationController | displayPdeDealerInvoice end method");
		return new ModelAndView("dmPdeDealerInvoice", "command","message");
	}
	
	@RequestMapping("/saveDealerInvoice")
	public void saveDealerInvoice(HttpServletRequest  request,HttpServletResponse  response) throws IOException, ServletException  {
		 super.doGet(request, response);
			log.info("DmPdeQuotationController | saveDealerInvoice() | :- START");
			HttpSession session = request.getSession();
			ServletContext ctx=session.getServletContext();
			try {
				Gson gson = new Gson();		
				 HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
			        LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));		
					UserInfoDTO uiv=new UserInfoDTO();
					uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();		 
					String userId = uiv.getUserId();
					String invoiceSaveStr=request.getParameter("invoiceSaveStr"); 
					String invoiceDeleteStr = request.getParameter("invoiceDeleteStr"); 
					ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
					String dmId = prospectListDTO.getLoanDetailProspectId();
					
					HashMap returnMap=null;
					HashMap returnSaveMap= new HashMap();
					ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));
					
					
					  String authMode=activityInfo.getActivityMode();
					  String authStatus="";
					  String screenId = "";
					  if(authMode.equalsIgnoreCase("M"))
					 {
						 authStatus="P";
					 }
					 else
					 {
						 authStatus= request.getParameter("authStatus");
					 }
					//1.0.0.4 add start
					if(request.getAttribute("screenId") != null){
						screenId = (String)request.getAttribute("screenId");
					}
					//1.0.0.4 add end
					  
					  
					returnSaveMap=(HashMap)dmPdeQuotationBO.saveDealerInvoiceDtl(dmId, authMode, authStatus, invoiceSaveStr, invoiceDeleteStr, screenId, userId, dbConnectionMapLMS);
					
					
					String returnSaveMapStr=gson.toJson(returnSaveMap);
				
				log.info("DmPdeQuotationController | saveDealerInvoice() | :- value " );
				PrintWriter out = response.getWriter();
				out.println(returnSaveMapStr);
				out.flush();
				out.close();
			} catch (Exception e) {
				e.printStackTrace();
				log.error("DmPdeQuotationController | saveDealerInvoice() |" + e.getMessage() + "| :-END");
			} finally {
				session = null;
			}
			log.info("DmPdeQuotationController | saveDealerInvoice() | :- END");
		
	}
	
	
	//1.0.0.5 add end
	
	
	
	// 1.0.0.8 start
	@RequestMapping("/displayPdeDealerPayments")
	public ModelAndView displayPdeDealerPayments(HttpServletRequest  request,HttpServletResponse  response) {
		try 
	    {		
			 super.doGet(request, response);
		     log.info("DmPdeQuotationController | displayPdeDealerPayments Start method");
		     Gson gson = new Gson();		
				
			HttpSession session = request.getSession();
	        ServletContext ctx=session.getServletContext();
	        HashMap dbConnectionMapQuotation = (HashMap)ctx.getAttribute("dbConnectionMapQUOTATION");
	        HashMap dbConnectionMapLos = (HashMap)ctx.getAttribute("dbConnectionMapLOS");
	        HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
	      //  String quotationId=(String)session.getAttribute("quotationId");
	        LOSSessionInformationDTO lOSSessionInformationDTO =(LOSSessionInformationDTO)session.getAttribute("losSessionInformationDTO");
			//String prospectId = lOSSessionInformationDTO.getProspectId();
	        LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));		
			UserInfoDTO uiv=new UserInfoDTO();
			uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();		 
			String userId = uiv.getUserId();
			
			ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));
			String authMode=activityInfo.getActivityMode();
			
			String entityId=session.getAttribute("entityId").toString();
			String quotationID="";
			quotationID=lOSSessionInformationDTO.getProspectId();
			String mastersListStr="";
			String viewModeFlag="N";   // 1.0.0.3 start
			String screenId ="";//1.0.0.4 add
			
			ScreenModeDTO screenModes=null;
			ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
			StaticInfoBO staticInfoBO = new StaticInfoBO();
			StaticInfoDTO staticInfoDTO = new StaticInfoDTO();
			staticInfoDTO =  staticInfoBO.getStaticInfo(prospectListDTO.getProspectNo(),dbConnectionMapLos);
			if(session.getAttribute("StaticInfo") != null) {
				session.removeAttribute("StaticInfo");
			}
			session.setAttribute("StaticInfo", staticInfoDTO);
			
			if(request.getAttribute("screenModes")!=null)
			{
			    screenModes = (ScreenModeDTO) request.getAttribute("screenModes");
			    
			    viewModeFlag=(String)screenModes.getViewMode();
			} 
			
			
			if(request.getAttribute("screenId") != null){
				screenId = (String)request.getAttribute("screenId");
			}
			
			
			String dmId = prospectListDTO.getLoanDetailProspectId();
			
			HashMap dmPdeQuotationDtlsMap= dmPdeQuotationBO.getdmPdeQuotationDtls(dmId,authMode,userId,screenId, dbConnectionMapLMS);
			String dmPdeQuotationDtlsStr=gson.toJson(dmPdeQuotationDtlsMap);
			request.setAttribute("dmPdeQuotationDtlsStr", dmPdeQuotationDtlsStr);
			
			ScreenModeDTO screenModeDTO = new ScreenModeDTO();
			
			screenModeDTO = (ScreenModeDTO) request.getAttribute("screenModes");
			 screenModeDTO.setScreenName("DEALER PAYMENTS");
			 //change start of 1.0.0.1
			 screenModeDTO.setViewMode("N");
			 request.setAttribute("screenModes", screenModeDTO);
			//change end of 1.0.0.1
		} 
        catch (Exception e) 
        {
        	e.printStackTrace();
        	log.error("DmPdeQuotationController | displayPdeDealerPayments |" + e.getMessage() + "| :-END");
		}	
		log.info("DmPdeQuotationController | displayDealerPayments end method");
		return new ModelAndView("displayPdeDealerPayments", "command","message");
	}
	//1.0.0.8 end
	
	//1.0.0.10 start - RC, RM and Insurance details screen
	@RequestMapping("/displayRcRmInsurance")
	public ModelAndView displayRcRmInsurance(HttpServletRequest  request,HttpServletResponse  response) {
		try 
	    {		
			 super.doGet(request, response);
		     log.info("DmPdeQuotationController | displayRcRmInsurance Start method");
		     Gson gson = new Gson();		
				
			HttpSession session = request.getSession();
	        ServletContext ctx=session.getServletContext();
	        HashMap dbConnectionMapQuotation = (HashMap)ctx.getAttribute("dbConnectionMapQUOTATION");
	        HashMap dbConnectionMapLos = (HashMap)ctx.getAttribute("dbConnectionMapLOS");
	        HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
	      
	        LOSSessionInformationDTO lOSSessionInformationDTO =(LOSSessionInformationDTO)session.getAttribute("losSessionInformationDTO");
			LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));		
			UserInfoDTO uiv=new UserInfoDTO();
			uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();		 
			String userId = uiv.getUserId();
			
			ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));
			String authMode=activityInfo.getActivityMode();
			
			String screenId ="";
			ScreenModeDTO screenModes=null;
			
			if(request.getAttribute("screenId") != null){
				screenId = (String)request.getAttribute("screenId");
			}
			
			ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
			StaticInfoBO staticInfoBO = new StaticInfoBO();
			StaticInfoDTO staticInfoDTO = new StaticInfoDTO();
			staticInfoDTO =  staticInfoBO.getStaticInfo(prospectListDTO.getProspectNo(),dbConnectionMapLos);
			if(session.getAttribute("StaticInfo") != null) {
				session.removeAttribute("StaticInfo");
			}
			session.setAttribute("StaticInfo", staticInfoDTO);
			
			String dmId = prospectListDTO.getLoanDetailProspectId();
			
			HashMap dmPdeRcInsDtlsMap= dmPdeQuotationBO.getdmPdeQuotationDtls(dmId,authMode,userId,screenId, dbConnectionMapLMS);
			String dmPdeRcInsDtlsStr=gson.toJson(dmPdeRcInsDtlsMap);
			request.setAttribute("dmPdeRcInsDtlsStr", dmPdeRcInsDtlsStr);
			
			ScreenModeDTO screenModeDTO = new ScreenModeDTO();
			
			screenModeDTO = (ScreenModeDTO) request.getAttribute("screenModes");
			 screenModeDTO.setScreenName("RC, RM AND INSURANCE");
			 screenModeDTO.setViewMode("N");
			 request.setAttribute("screenModes", screenModeDTO);
		} 
        catch (Exception e) 
        {
        	e.printStackTrace();
        	log.error("DmPdeQuotationController | displayRcRmInsurance |" + e.getMessage() + "| :-END");
		}	
		log.info("DmPdeQuotationController | displayRcRmInsurance end method");
		return new ModelAndView("dmPdeRcInsurance", "command","message");
	}
	
	@RequestMapping("/saveRcRmInsuranceDetail")
	public void saveRcRmInsuranceDetail(MultipartHttpServletRequest  request,HttpServletResponse  response) throws IOException, ServletException  {
		 super.doGet(request, response);
			log.info("DmPdeQuotationController | saveRcRmInsuranceDetail() | :- START");
			HttpSession session = request.getSession();
			ServletContext ctx=session.getServletContext();
			try {
				Gson gson = new Gson();
				 HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
				 HashMap dbConnectionMapLOS = (HashMap)ctx.getAttribute("dbConnectionMapLOS");
			        LLMSessionInformationDTO lLMInformationDTO=(LLMSessionInformationDTO)session.getAttribute(llmConstants.getString(LLMConstant.llmSessionUserInformationDTO));
					UserInfoDTO uiv=new UserInfoDTO();
					uiv=( UserInfoDTO)lLMInformationDTO.getUserInfoDTO();
					String userId = uiv.getUserId();
					String rcSaveStr = request.getParameter("RC_SAVE_STR");
					String insSaveStr = request.getParameter("INS_SAVE_STR");
					String authRemarks = request.getParameter("authRemarks");
					ProspectListDTO prospectListDTO =(ProspectListDTO)session.getAttribute("prospectListInfo");
					String dmId = prospectListDTO.getLoanDetailProspectId();

					HashMap returnSaveMap= new HashMap();
					ActivityInfoDTO activityInfo = (ActivityInfoDTO)session.getAttribute(llmHomeConstants.getString(LLMHomeConstant.activityInfo));


					  String authMode=activityInfo.getActivityMode();
					  String authStatus="";
					  String screenId = "";
					  if(authMode.equalsIgnoreCase("M"))
					 {
						 authStatus="P";
					 }
					 else
					 {
						 authStatus= request.getParameter("authStatus");
					 }
					if(request.getAttribute("screenId") != null){
						screenId = (String)request.getAttribute("screenId");
					}

					returnSaveMap=(HashMap)dmPdeQuotationBO.savePdeRcInsuranceDtl(dmId, authMode, authStatus, rcSaveStr, insSaveStr, authRemarks, userId, screenId, dbConnectionMapLMS);

					//1.0.0.11 start - document upload to S3/DMS on successful save
					if(returnSaveMap!=null && "S".equalsIgnoreCase((String)returnSaveMap.get("Status")))
					{
						uploadRcInsDocuments(request, dmId, authMode, userId, uiv.getUserFirstName(), screenId, dbConnectionMapLMS, dbConnectionMapLOS, ctx);
					}
					//1.0.0.11 end


					String returnSaveMapStr=gson.toJson(returnSaveMap);
				
				log.info("DmPdeQuotationController | saveRcRmInsuranceDetail() | :- value " );
				PrintWriter out = response.getWriter();
				out.println(returnSaveMapStr);
				out.flush();
				out.close();
			} catch (Exception e) {
				e.printStackTrace();
				log.error("DmPdeQuotationController | saveRcRmInsuranceDetail |" + e.getMessage() + "| :-END");
			} finally {
				session = null;
			}
			log.info("DmPdeQuotationController | saveRcRmInsuranceDetail() | :- END");

	}
	//1.0.0.10 end

	//1.0.0.11 start - RC Copy / Insurance Policy document upload on screen save
	private void uploadRcInsDocuments(MultipartHttpServletRequest request, String dmId, String authMode, String userId, String userName, String screenId, HashMap dbConnectionMapLMS, HashMap dbConnectionMapLOS, ServletContext ctx)
	{
		try
		{
			// RC Copy - doc id 1200000102, objectId = dmId
			MultipartFile rcFile = request.getFile("RC_COPY_FILE");
			if(rcFile!=null && rcFile.getSize()>0)
			{
				uploadRcInsDocument(rcFile, "1200000102", dmId, userId, userName, ctx, dbConnectionMapLOS);
			}

			// Insurance Policy documents - doc id 1200000103, objectId = INSURANCE_DTL_ID per row
			List insRows = null;
			boolean insRowsFetched = false;
			for(int i=0; ; i++)
			{
				MultipartFile insFile = request.getFile("INS_FILE_"+i);
				String insDtlIdParam = request.getParameter("INS_DTL_ID_"+i);
				if(insFile==null && insDtlIdParam==null)
				{
					break;
				}
				if(insFile!=null && insFile.getSize()>0)
				{
					String insDtlId = insDtlIdParam;
					if(insDtlId==null || insDtlId.trim().length()==0)
					{
						// new row - fetch saved cursor to get generated INSURANCE_DTL_ID by row index
						if(!insRowsFetched)
						{
							insRowsFetched = true;
							HashMap dtlsMap = dmPdeQuotationBO.getdmPdeQuotationDtls(dmId, authMode, userId, screenId, dbConnectionMapLMS);
							if(dtlsMap!=null)
							{
								Object o = dtlsMap.get("P_CUR_INS_DTLS");
								if(o instanceof List)
								{
									insRows = (List)o;
								}
							}
						}
						if(insRows!=null && i<insRows.size())
						{
							Object row = insRows.get(i);
							if(row instanceof Map)
							{
								Object idObj = ((Map)row).get("INSURANCE_DTL_ID");
								insDtlId = idObj!=null?idObj.toString():"";
							}
						}
					}
					if(insDtlId!=null && insDtlId.trim().length()>0)
					{
						uploadRcInsDocument(insFile, "1200000103", insDtlId.trim(), userId, userName, ctx, dbConnectionMapLOS);
					}
					else
					{
						log.error("saveRcRmInsuranceDetail - INSURANCE_DTL_ID not available for row "+i+", document not uploaded");
					}
				}
			}
		}
		catch(Exception e)
		{
			log.error("uploadRcInsDocuments - Exception - "+e.getMessage());
		}
	}

	private void uploadRcInsDocument(MultipartFile mpf, String objectType, String objectId, String userId, String userName, ServletContext ctx, HashMap dbConnectionMapLOS)
	{
		String folder = (String)ctx.getAttribute("customerPhoto");
		FileOutputStream outFlie = null;
		try
		{
			byte[] bytes = mpf.getBytes();
			String fileName = mpf.getOriginalFilename();
			String fileExt = fileName.substring(fileName.lastIndexOf("."), fileName.length());
			fileName = objectId + "_" + fileName;
			fileName = fileName.replaceAll("/","");
			File file = new File(folder+fileName);
			outFlie = new FileOutputStream(file);
			outFlie.write(bytes);
			outFlie.flush();
			outFlie.close();

			ObjectHandlingBO objectHandlingBO = new ObjectHandlingBO();
			ObjectHandlingDTO objectHandlingDTO = new ObjectHandlingDTO();
			objectHandlingDTO.setFile(file);
			objectHandlingDTO.setStrObjectType(objectType);
			objectHandlingDTO.setStrUserID(""+userId);
			objectHandlingDTO.setStrObjectID(objectId);
			objectHandlingDTO.setStrFileName(fileName);
			objectHandlingDTO.setStrStatus("A");

			String newFileName = folder+"/"+fileName;
			File newFile = new File(newFileName);
			file.renameTo(newFile);
			objectHandlingDTO.setFile(newFile);
			String fileUploadFlag = "Y";

			if(documentStorageType.equals("DMS"))
			{
				HashMap<String, String> dmsResponseMap = new DMSCloudService().uploadDocumentToDMSCloud(newFile, fileName, userName, "Customer");
				String dmsStatus = dmsResponseMap.get("status");
				if("SUCCESS".equalsIgnoreCase(dmsStatus))
				{
					objectHandlingDTO.setStrFileName(dmsResponseMap.get("responseData"));
				}
				else
				{
					fileUploadFlag = "N";
				}
			}
			else if(documentStorageType.equals("AWS"))
			{
				try
				{
					Region region = Region.AP_SOUTH_1;
					S3Client s3Client = S3Client.builder()
							.region(region)
							.credentialsProvider(customCredentialsProvider)
							.build();
					PutObjectRequest createFolderRequest = PutObjectRequest.builder()
							.bucket(resourcelos.getString("los.AWSBucketName"))
							.key(resourcelos.getString("los.AWSFileUploadPath"))
							.build();
					s3Client.putObject(createFolderRequest, RequestBody.fromBytes(new byte[0]));
					PutObjectRequest uploadFileRequest = PutObjectRequest.builder()
							.bucket(resourcelos.getString("los.AWSBucketName"))
							.key(resourcelos.getString("los.AWSFileUploadPath") + newFile.getName())
							.build();
					s3Client.putObject(uploadFileRequest, RequestBody.fromFile(java.nio.file.Paths.get(newFileName)));
					log.info("AWS file uploaded successfully on S3 Bucket - "+newFileName);
				}
				catch(Exception e)
				{
					fileUploadFlag = "N";
					log.error("AWS File Upload Exception - "+e.getMessage());
				}
			}
			else if(documentStorageType.equals("SFTP"))
			{
				try
				{
					FileTransferUtility fileTransferUtility = new FileTransferUtility();
					fileTransferUtility.transferToSFTPServer(newFileName);
				}
				catch(Exception ex)
				{
					fileUploadFlag = "N";
					log.error("SFTP upload exception - "+ex.getMessage());
				}
			}

			Map<String, String> returnMap = null;
			if(documentStorageType.equals("DATABASE"))
			{
				returnMap = objectHandlingBO.saveObject(objectHandlingDTO, dbConnectionMapLOS);
			}
			else
			{
				if(fileUploadFlag.equalsIgnoreCase("Y"))
				{
					returnMap = objectHandlingBO.saveObjectFileServer(objectHandlingDTO, dbConnectionMapLOS);
				}
			}
			if(newFile.exists())
			{
				newFile.delete();
			}
			if(file.exists())
			{
				file.delete();
			}
			log.info("uploadRcInsDocument - objectType="+objectType+" objectId="+objectId+" status="+(returnMap!=null?returnMap.get("status"):"NA"));
		}
		catch(Exception e)
		{
			log.error("uploadRcInsDocument - Exception - "+e.getMessage());
		}
	}
	//1.0.0.11 end

	AwsCredentialsProvider customCredentialsProvider = new AwsCredentialsProvider() {
	    @Override
	    public AwsCredentials resolveCredentials() {
	        return AwsBasicCredentials.create(resourcelos.getString("los.AWSAccessKey"), resourcelos.getString("los.AWSSecretKey"));
	    }
	};


		}
