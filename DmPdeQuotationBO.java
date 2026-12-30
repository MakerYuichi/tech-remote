/*+  File NAME 	: DmPdeQuotationBO.java
+  PURPOSE		: 
+  CREATED BY	: 
+  CREATION DATE	: 
+  INITIAL VERSION : 1.0.0.0
+  **********************************************************************************************************************************
+  VERSION NO   UPDATED BY       UPDATED ON      REASON FOR CHANGE
+  1.0.0.1      Sunny Pathak     12-SEP-2019     Changes for User details section
+  1.0.0.2		Sunny Pathak	 22-Sep-2020	 CR:- New screen added Dealer Invoice detail
 	1.0.0.3		Jagannath	     26-Aug-2021	 CR:- Add new tab for dealer payments under pde section
 	1.0.0.4		Sanchi Agarwal	 29-Dec-2026	 RC, RM and Insurance details screen under DM PDE
+  **********************************************************************************************************************************
*/
package qc.lms.model.bo;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Component;

import qc.dal.DAL;
import qc.dal.dto.ParameterDTO;
import qc.dal.exception.DBConnectionException;
import qc.dal.util.DBConnection;
import qc.dal.util.PrintParameterList;
import qc.los.dto.DisbursalInfoDto;
import qc.quotation.controller.form.QuotationCashFlowForm;

import qc.quotation.controller.form.AssetForm;


@Component
public class DmPdeQuotationBO {


	protected static Logger log = Logger.getLogger(AssetModificationBO.class);
	Locale locale = new Locale("en","US");
	
	public HashMap getdmPdeQuotationDtls(String dmId,String authMode,String userId,String ScreenId, Map dbConnectionMap)
	{
		HashMap returnMap=null;
		DAL dal=new DAL();
    	int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDTO = new ParameterDTO();
		
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		  {
				procName="{call QC_LMS.PKG_LMS_PDE_MAIN.PR_GET_DM_PDE_QUOTATION(?,?,?,?,? ,?,?,?,?,? ,?,?,?,?,? ,?,?,?,?,?)}"; // parameter added by 1.0.0.1, 1.0.0.3, 1.0.0.4
				//1
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dmId));//PN_DM_ID
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,authMode));//P_AUTH_MODE
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,userId));//PN_USER_ID
			 	//4
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //P_FC_METHOD_ID
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //P_DISC_PER
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //P_CUR_PENALTY_PER_SCH
			 	//7
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //P_OLD_DISC_PER
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //P_OLD_CUR_PENALTY_PER_SCH
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //P_ENABLE_SEND_TO_AUTHOR_FLAG
			 	//10
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //P_AUTH_REMARKS
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //P_AUTH_STATUS
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //EXEC_STATUS
			 	//13
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //P_MESSAGE
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //P_CUR_USER_DTLS // added by 1.0.0.1
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,ScreenId)); //P_CUR_USER_DTLS // added by 1.0.0.1
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //P_OLD_CUR_USER_DTLS // added by 1.0.0.1
			 	
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //P_OLD_DEALER_PYMNT_DTLS // added by 1.0.0.3
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //P_CURR_DEALER_PYMNT_DTLS // added by 1.0.0.3
				//added by 1.0.0.4 - order as per proc signature: insurance cursor then RC cursor
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //PCUR_INSURANCE_DTLS
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //PCUR_RC_DTL
		  }
		try
		{
			dal.processSPROC(procName, arrParameter,dbConnectionMap);
			ArrayList list=null;
			returnMap=new HashMap();
			
			String fcMethodId="";
			String discPer="";
			String discPerOld="";
			String enableFlag="";
			String authRemarks="";
			String status="";
			String msg="";
			String authStatus="";
			
			if(((ParameterDTO) arrParameter.get(3)).getParameterValue() != null)
			fcMethodId =  ((ParameterDTO) arrParameter.get(3)).getParameterValue().toString();	
			if(((ParameterDTO) arrParameter.get(4)).getParameterValue() != null)
			discPer =  ((ParameterDTO) arrParameter.get(4)).getParameterValue().toString();		
			
			parameterDTO = (ParameterDTO)arrParameter.get(5);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("P_CUR_PENALTY_PER_SCH", list);
			
			if(((ParameterDTO) arrParameter.get(6)).getParameterValue() != null)
			discPerOld =  ((ParameterDTO) arrParameter.get(6)).getParameterValue().toString();		
			
			parameterDTO = (ParameterDTO)arrParameter.get(7);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("P_OLD_CUR_PENALTY_PER_SCH", list);
			
			//Add start by 1.0.0.1
			parameterDTO = (ParameterDTO)arrParameter.get(13);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("PCUR_USER_DTLS", list);
			//Add end by 1.0.0.1
			//add start by sunny
			parameterDTO = (ParameterDTO)arrParameter.get(15);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("P_OLD_CUR_USER_DTLS", list);
			//add end by sunny
			//P_OLD_CUR_USER_DTLS
			
			//Sunny add start
			/*parameterDTO = (ParameterDTO)arrParameter.get(14);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("PCUR_VENDOR_DETAILS", list);*/
			//sunny Add end
			if(((ParameterDTO) arrParameter.get(8)).getParameterValue() != null)
			enableFlag =  ((ParameterDTO) arrParameter.get(8)).getParameterValue().toString();		
			
			if(((ParameterDTO) arrParameter.get(9)).getParameterValue() != null)
			authRemarks =  ((ParameterDTO) arrParameter.get(9)).getParameterValue().toString();	
			
			if(((ParameterDTO) arrParameter.get(10)).getParameterValue() != null)
			authStatus =  ((ParameterDTO) arrParameter.get(10)).getParameterValue().toString();
			
		//	status =  ((ParameterDTO) arrParameter.get(10)).getParameterValue().toString();		
		//	msg =  ((ParameterDTO) arrParameter.get(11)).getParameterValue().toString();		
			
			returnMap.put("fcMethodId", fcMethodId);
			returnMap.put("discPer", discPer);
			returnMap.put("discPerOld", discPerOld);
			returnMap.put("enableFlag", enableFlag);
			returnMap.put("authRemarks", authRemarks);
			returnMap.put("authStatus", authStatus);
			//returnMap.put("status", status);
		//	returnMap.put("msg", msg);
			
			//add start by 1.0.0.3
			parameterDTO = (ParameterDTO)arrParameter.get(16);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("P_OLD_DEALER_PYMNT_DTLS", list);
			
			parameterDTO = (ParameterDTO)arrParameter.get(17);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("P_CURR_DEALER_PYMNT_DTLS", list);
			//add end by 1.0.0.3
			//add start by 1.0.0.4 - order as per proc signature: insurance cursor then RC cursor
			parameterDTO = (ParameterDTO)arrParameter.get(18);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("P_CUR_INS_DTLS", list);
			
			parameterDTO = (ParameterDTO)arrParameter.get(19);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("P_CUR_RC_DTLS", list);
			//add end by 1.0.0.4
		}
		catch (DBConnectionException dce) 
		{
			log.error("DBConnectionException - "+dce.getMessage());
		}
		catch (Exception e) 
		{
			log.error("Exception - "+e.getMessage());
		}
 		log.info("End");
			
		return returnMap;
	}

	
	public HashMap savedmPdeQuotationDtls(String dmId, String authMode,String authStatus,String fcMethodId,String discPer,String penaltyStr,String authRemarks, String userId,String userDtl,String dealerDtl, String screenId, Map dbConnectionMap ) // added by 1.0.0.1
	{
		log.info("Start");
		DAL dal=new DAL();
    	int parameterCount=0; 
		ArrayList arrParameter=new ArrayList();		
		String procName=null;		
	
		String stringMsg=null;
		String status="";
		HashMap returnMap=new HashMap();	
		Connection connection=DBConnection.getConnection(dbConnectionMap);
		parameterCount=0;
		
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call QC_LMS.PKG_LMS_PDE_MAIN.PR_SAVE_DM_PDE_QUOTATION(?,?,?,?,?, ?,?,?,?,? ,?,?,?,?,?)}"; // parameter added by 1.0.0.1 for user details, 1.0.0.3
			//1
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dmId));//PN_DM_ID
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,authMode)); //P_AUTH_MODE
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,authStatus)); //P_AUTH_STATUS
			//4
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"^")); //PC_RECORD_SEPARATOR
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"~")); //PC_FIELD_SEPARATOR
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,fcMethodId)); //P_FC_METHOD_ID
			//7
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,discPer)); //P_DISC_PER
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,penaltyStr)); //P_PENALTY_PER_SCH
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,authRemarks)); //P_AUTH_REMARKS
			//10
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,userId)); //PN_USER_ID
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //PC_OUT_STATUS
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //PC_OUT_MESSAGE
			//13
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,userDtl));//PC_USER_DTLS // added by 1.0.0.1
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,screenId));
			//
			
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dealerDtl)); //added by 1.0.0.3 for PC_DEALER_PYMNT_DTLS
		}			
	
		try
		{
			connection.setAutoCommit(false);
			dal.processSPROC(procName, arrParameter,dbConnectionMap,connection);
			status =  ((ParameterDTO) arrParameter.get(10)).getParameterValue().toString();			
			stringMsg = ((ParameterDTO) arrParameter.get(11)).getParameterValue().toString();
			
			
			if ("S".equalsIgnoreCase(status))
			{
				DBConnection.commitTransaction(connection);
			}
			else
			{
				DBConnection.rollbackTransaction(connection);
				log.error("processSPROC - FAIL:"+stringMsg);
			}
		}catch (Exception e)
		{
			status = "F";			
			log.error("Exception - "+e.getMessage());
			DBConnection.rollbackTransaction(connection);
		}
		finally
		{
			DBConnection.closeConnection(connection);
		}
		returnMap.put("Status",status);
		returnMap.put("Msg",stringMsg);
		
		log.info("End");
		return returnMap;
	}
	//1.0.0.2 add start
	public HashMap getDealerInvDtls(String prospectId,String userId,String actionId,String authMode,Map dbConnectionMap)
	{
		log.info("Start | getDealerInvDtls");
		HashMap returnMap=null;
		DAL dal=new DAL();
    	int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDTO = new ParameterDTO();
		HashSet<ArrayList> paymentSetObj =new HashSet<ArrayList>();
		
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		  {
			    procName="{call QC_LOS.PKG_LEASE_OFFLINE_ACTION.PR_GET_DEALER_INV_DTLS(?,?,?,?,? ,?,?,?,?,?,?)}";
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+userId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+actionId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			 	
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+authMode));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			 	
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
		  }
		
		try {
			dal.processSPROC(procName, arrParameter,dbConnectionMap);
			ArrayList list=null;
			String status="";
			String msg = "";
			String enableFlag = "";
			returnMap=new HashMap();
			
			parameterDTO = (ParameterDTO)arrParameter.get(3);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("PCUR_DEALER_INV_DTLS", list);
			
			parameterDTO = (ParameterDTO)arrParameter.get(4);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("PCUR_OLD_DEALER_INV_DTLS", list);
			
			parameterDTO = (ParameterDTO)arrParameter.get(5);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("PC_DEALER_PYMT_DTLS", list);
			
			parameterDTO = (ParameterDTO)arrParameter.get(6);			
			list=(ArrayList)parameterDTO.getParameterValue();
			returnMap.put("TRANSACTION_DETAILS_MASTER", list);
			
			parameterDTO = (ParameterDTO)arrParameter.get(7);			
			enableFlag=(String)parameterDTO.getParameterValue();
			returnMap.put("enableFlag", enableFlag);
			
			parameterDTO = (ParameterDTO)arrParameter.get(9);			
			status=(String)parameterDTO.getParameterValue();
			returnMap.put("PC_STATUS", list);
			
			parameterDTO = (ParameterDTO)arrParameter.get(10);			
			msg=(String)parameterDTO.getParameterValue();
			returnMap.put("PC_MESSAGE", list);
		} 
		catch (DBConnectionException dce) 
		{
			log.error("DBConnectionException - FAIL:");
			log.error("DBConnectionException - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("DBConnectionException - "+dce.getMessage());
		}
		catch (Exception e) 
		{
			log.error("Exception - FAIL:");
			log.error("Exception - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("Exception - "+e.getMessage());
			e.printStackTrace();
		}
		log.info("End" );
		
		
		return returnMap;
	}
	
	public HashMap saveDealerInvoiceDtl(String prospectId,String authMode,String authStatus,String invoiceSaveStr,String invoiceDeleteStr,String screenId,String userId,Map dbConnectionMap)
	{
		log.info("Start | getDealerInvDtls");
		HashMap returnMap=null;
		DAL dal=new DAL();
    	int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDTO = new ParameterDTO();
		HashSet<ArrayList> paymentSetObj =new HashSet<ArrayList>();
		Connection connection=null;
		
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		  {
			    procName="{call QC_LOS.PKG_LEASE_OFFLINE_ACTION.PR_SAVE_DEALER_INV_DTLS(?,?,?,?,? ,?,?,?,?,? ,?)}";
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+invoiceSaveStr));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+invoiceDeleteStr));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"^"));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"~"));
			 	
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+userId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+screenId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+authMode));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+authStatus));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
		  }
		
		try {
			connection=DBConnection.getConnection(dbConnectionMap);
			connection.setAutoCommit(false);
			dal.processSPROC(procName, arrParameter,dbConnectionMap);
			ArrayList list=null;
			String status="";
			String msg = "";
			returnMap=new HashMap();
			
			parameterDTO = (ParameterDTO)arrParameter.get(9);			
			status=(String)parameterDTO.getParameterValue();
			returnMap.put("PC_STATUS", status);
			
			parameterDTO = (ParameterDTO)arrParameter.get(10);			
			msg=(String)parameterDTO.getParameterValue();
			returnMap.put("PC_MESSAGE", msg);
			
			if(status.equalsIgnoreCase("S")) {
				DBConnection.commitTransaction(connection);
			}
			else {
				DBConnection.rollbackTransaction(connection);
				log.error("processSPROC - FAIL:");
				log.error("processSPROC - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			}
		} 
		catch (DBConnectionException dce) 
		{
			log.error("DBConnectionException - FAIL:");
			log.error("DBConnectionException - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("DBConnectionException - "+dce.getMessage());
		}
		catch (Exception e) 
		{
			log.error("Exception - FAIL:");
			log.error("Exception - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("Exception - "+e.getMessage());
			e.printStackTrace();
		}
		log.info("End" );
		
		
		return returnMap;
	}
	//1.0.0.2 add end
	
	//1.0.0.4 start - RC, RM and Insurance details screen
	public HashMap savePdeRcInsuranceDtl(String dmId, String authMode,String authStatus,String rcSaveStr,String insSaveStr,String authRemarks, String userId,String screenId, Map dbConnectionMap )
	{
		log.info("Start | savePdeRcInsuranceDtl");
		DAL dal=new DAL();
    	int parameterCount=0; 
		ArrayList arrParameter=new ArrayList();		
		String procName=null;		

		String stringMsg=null;
		String status="";
		HashMap returnMap=new HashMap();	
		Connection connection=DBConnection.getConnection(dbConnectionMap);
		parameterCount=0;
		
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call QC_LMS.PKG_LMS_PDE_MAIN.PR_SAVE_DM_PDE_QUOTATION(?,?,?,?,?, ?,?,?,?,? ,?,?,?,?,? ,?,?)}"; // PC_RC_DTLS & PC_INS_DTLS added by 1.0.0.4
			//1
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dmId));//PN_DM_ID
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,authMode)); //P_AUTH_MODE
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,authStatus)); //P_AUTH_STATUS
			//4
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"^")); //PC_RECORD_SEPARATOR
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"~")); //PC_FIELD_SEPARATOR
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"")); //P_FC_METHOD_ID
			//7
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"")); //P_DISC_PER
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"")); //P_PENALTY_PER_SCH
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,authRemarks)); //P_AUTH_REMARKS
			//10
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,userId)); //PN_USER_ID
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //PC_OUT_STATUS
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); //PC_OUT_MESSAGE
			//13
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""));//PC_USER_DTLS
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,screenId)); //P_SCREEN_ID
			//
			
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"")); //PC_DEALER_PYMNT_DTLS
			//added by 1.0.0.4 - order as per proc signature: PC_INSURANCE_DTLS then PC_RC_DTL
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,insSaveStr)); //PC_INSURANCE_DTLS
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,rcSaveStr)); //PC_RC_DTL
		}			

		try
		{
			connection.setAutoCommit(false);
			dal.processSPROC(procName, arrParameter,dbConnectionMap,connection);
			status =  ((ParameterDTO) arrParameter.get(10)).getParameterValue().toString();			
			stringMsg = ((ParameterDTO) arrParameter.get(11)).getParameterValue().toString();
			
			
			if ("S".equalsIgnoreCase(status))
			{
				DBConnection.commitTransaction(connection);
			}
			else
			{
				DBConnection.rollbackTransaction(connection);
				log.error("processSPROC - FAIL:"+stringMsg);
			}
		}catch (Exception e)
		{
			status = "F";			
			log.error("Exception - "+e.getMessage());
			DBConnection.rollbackTransaction(connection);
		}
		finally
		{
			DBConnection.closeConnection(connection);
		}
		returnMap.put("Status",status);
		returnMap.put("Msg",stringMsg);
		
		log.info("End");
		return returnMap;
	}
	//1.0.0.4 end
	
}


