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


import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.HashMap;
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
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.Gson;

import qc.common.dto.MastersDTO;
import qc.common.dto.StaticInfoDTO;
import qc.common.model.bo.MastersBO;
import qc.common.model.bo.StaticInfoBO;
import qc.dal.exception.DBConnectionException;
import qc.llm.dto.LLMSessionInformationDTO;
import qc.llm.util.LLMConstant;
import qc.llmhome.dto.ActivityInfoDTO;
import qc.llmhome.dto.ProspectListDTO;
import qc.llmhome.util.LLMHomeConstant;
import qc.lms.model.bo.DmPdeQuotationBO;
import qc.los.dto.LOSSessionInformationDTO;
import qc.los.dto.ScreenModeDTO;
import qc.quotation.controller.action.QuotationWorkFlowAuth;
import qc.quotation.util.Constant;
import qc.sso.dto.UserInfoDTO;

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
	@RequestMapping("/displayPdeRcInsurance")
	public ModelAndView displayPdeRcInsurance(HttpServletRequest  request,HttpServletResponse  response) {
		try 
	    {		
			 super.doGet(request, response);
		     log.info("DmPdeQuotationController | displayPdeRcInsurance Start method");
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
        	log.error("DmPdeQuotationController | displayPdeRcInsurance |" + e.getMessage() + "| :-END");
		}	
		log.info("DmPdeQuotationController | displayPdeRcInsurance end method");
		return new ModelAndView("dmPdeRcInsurance", "command","message");
	}
	
	@RequestMapping("/savePdeRcInsuranceDetail")
	public void savePdeRcInsuranceDetail(HttpServletRequest  request,HttpServletResponse  response) throws IOException, ServletException  {
		 super.doGet(request, response);
			log.info("DmPdeQuotationController | savePdeRcInsuranceDetail() | :- START");
			HttpSession session = request.getSession();
			ServletContext ctx=session.getServletContext();
			try {
				Gson gson = new Gson();		
				 HashMap dbConnectionMapLMS = (HashMap)ctx.getAttribute("dbConnectionMapLMS");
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
					
					
					String returnSaveMapStr=gson.toJson(returnSaveMap);
				
				log.info("DmPdeQuotationController | savePdeRcInsuranceDetail() | :- value " );
				PrintWriter out = response.getWriter();
				out.println(returnSaveMapStr);
				out.flush();
				out.close();
			} catch (Exception e) {
				e.printStackTrace();
				log.error("DmPdeQuotationController | savePdeRcInsuranceDetail |" + e.getMessage() + "| :-END");
			} finally {
				session = null;
			}
			log.info("DmPdeQuotationController | savePdeRcInsuranceDetail() | :- END");
		
	}
	//1.0.0.10 end
	

		}
