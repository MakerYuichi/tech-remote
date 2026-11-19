/*
 * 
 * +  VERSION NO   UPDATED BY       UPDATED ON      	REASON FOR CHANGE
 * 
 * +1.0.0.0.1		Apurva			08 feb 2018	     	for po report  
 * +1.0.0.0.2    	Apurva          09th march 2018  	for email button
 *  1.0.0.3			Nishant			13-Jul-2018			LEASE CAM CR	
 * 1.0.0.5          Apurva          23-july-2018      QA bug-Id-55560 regarding other term and condition 
 * 1.0.0.6          Apurva          20-NOV-2018       making lable changes on approval level in case of DM only 
 * 1.0.0.7          Apurva          14-FEB-2019       LEASE CAM CR    
 * 1.0.0.8          ravi            14-sep-2019       code for check array size 
 * 1.0.0.9			Sunny			29-Sep-2020			Changes for dm workflow CR
 * 1.0.0.10         Ahtesham Husain 19-DEC-2022       KYC Complaince
 * 1.0.0.11         Hemant Kumar	 07-FEB-2023       CR- Implant dropdown added
 * 1.0.0.12         Narottam Biswal  22-NOV-2023       CR - LEI Requirement
 * 1.0.0.13         Narottam Biswal  01-Oct-2024       CR:- PO and LOI for equipment
 * 1.0.0.14         Sanchi Agarwal   19-Nov-2026       CR - MLA Agreement Information fields added
 */

package qc.los.model.bo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;



import qc.common.dto.MiscDTO;
import qc.common.dto.ReturnParamDTO;
import qc.common.util.PrintDBConnectionMap;
import qc.dal.DAL;
import qc.dal.dto.ParameterDTO;
import qc.dal.exception.DBConnectionException;
import qc.dal.util.DBConnection;
import qc.dal.util.PrintParameterList;
import qc.limit.dto.GroupLimitFormDTO;
import qc.los.controller.form.CreditDecisionForm;
import qc.los.dto.CreditDecisionDTO;
import qc.los.dto.CrofficerLavel;

import qc.los.dto.DocumentEntryDTO;
import qc.los.dto.WorkFlowDTO;

import qc.dal.util.PrintParameterList;

public class CreditDecisionBO 
{
	protected static Logger log = Logger.getLogger(CreditDecisionBO.class);
	Locale locale = new Locale("en","US");
	ResourceBundle resource = ResourceBundle.getBundle("resourceProperties.losConstants", locale);

	
	/**
	 * 
	 * @param ProspectId
	 * @param miscDTO
	 * @param dbConnectionMap
	 * @return
	 */
	public MiscDTO getLoanRange(int ProspectId,MiscDTO miscDTO,Map dbConnectionMap)
	{
		log.info("Start");
		//log.debug("getLoanRange - Parameter : \r\n                                                                            1. ProspectId = "+ProspectId+"; \r\n                                                                            2. MiscDTO = ("+miscDTO.getAllProperty()+"); \r\n                                                                            3. dbConnectionMap = ("+ PrintDBConnectionMap.printMap(dbConnectionMap) + ");\r\n");
		DAL dal=new DAL();
    	String minValue = "";
    	String maxValue = "";
    	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call Pkg_Los_Trn_Loan_Detail.GETLOANVALUERANGE(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+ProspectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call QC_LOS_FINAL.dbo.lostrnloandetail_getloanvaluerange(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+ProspectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call dbo.lostrnloandetail_getloanvaluerange(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+ProspectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(1);
			minValue =  parameterDto.getParameterValue().toString();
			
			parameterDto = (ParameterDTO)arrParameter.get(2);
			maxValue =  parameterDto.getParameterValue().toString();
			miscDTO.setProperty1(minValue);
			miscDTO.setProperty2(maxValue);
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
		}
		log.info("End"); 
		return miscDTO;
	}
	
	/**
	 * 
	 */
	
	
	
	
	
	/**
	 * 
	 * @param ProspectId
	 * @param dbConnectionMap
	 * @return
	 */
	public String isCPVDone(int ProspectId,Map dbConnectionMap)
	{
		log.info("Start"); 
		//log.debug("isCPVDone - Parameter : \r\n                                                                            1. ProspectId = "+ProspectId+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();
    	String CPVStatus = "";
    	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call PKG_LOS_RULES_OF_DECIMUS.PR_CPV_STATUS(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+ProspectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call QC_LOS_FINAL.dbo.LosRulesOfDecimus_PrCpvStatus(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+ProspectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call dbo.LosRulesOfDecimus_PrCpvStatus(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.INTEGER,ProspectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(1);
			CPVStatus =  parameterDto.getParameterValue().toString();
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
		}
		log.info("End"); 
		return CPVStatus;
	}
	
	/**
	 * 
	 * @param prospectNo
	 * @param dbConnectionMap
	 * @return
	 */
	public Map getLoanStatus(String prospectNo,Map dbConnectionMap)
	{
		log.info("Start");
		//log.debug("getLoanStatus - Parameter : \r\n                                                                            1. prospectNo = "+prospectNo+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();
		int loanStatusId;
		String loanStatusName = "";
    	String url = "";
    	Map map = new HashMap();
    	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call Pkg_Los_Staticinfo.GETLOANSTATUS(?,?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call dbo.LosStaticinfo _GetLoanStatus(?,?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call dbo.LosStaticinfo _GetLoanStatus(?,?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(1);
			loanStatusId =  Integer.parseInt(parameterDto.getParameterValue().toString());
			parameterDto = (ParameterDTO)arrParameter.get(2);
			loanStatusName =  parameterDto.getParameterValue().toString();
			parameterDto = (ParameterDTO)arrParameter.get(3);
			url =  parameterDto.getParameterValue().toString();
			
			map.put("LoanStatusId", loanStatusId);
			map.put("LoanStatusName", loanStatusName);
			map.put("url", url);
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
		}
		log.info("End");
		return map;
	}
	
	public String getLoanStatusAdvance(int prospectNo,String level,Map dbConnectionMap)
	{
		log.info("Start"); 
		//log.debug("getLoanStatusAdvance - Parameter : \r\n                                                                            1. prospectNo= "+prospectNo+"; \r\n                                                                            2. level = "+level+"; \r\n                                                                            3. dbConnectionMap = ("+ PrintDBConnectionMap.printMap(dbConnectionMap) + ");\r\n");
		DAL dal=new DAL();
    	String loanAdvanceStatus = "";
    	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call Pkg_Los_Staticinfo.GETLOANSTATUSADVANCE(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,level));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call dbo.LosStaticinfo _GetLoanStatusAdvance(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,level));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call dbo.LosStaticinfo _GetLoanStatusAdvance(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,level));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(2);
			loanAdvanceStatus =  parameterDto.getParameterValue().toString();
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
		}
		log.info("End");
		return loanAdvanceStatus;
	}
	
	
	
	/**
	 * 
	 * @param prospectNo
	 * @param dbConnectionMap
	 * @return
	 */
	public String getAssetCostLoanValue(String prospectNo,Map dbConnectionMap)
	{
		log.info("Start"); 
		//log.debug("getAssetCostLoanValue - Parameter : \r\n                                                                            1. prospectNo = "+prospectNo+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();
    	String assetCost = "";
    	String loanToValue = "";
    	String assetCostAndLoanToValue = "";
    	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call Pkg_Los_Trn_loan_detail.GETASSETCOSTLOANTOVALUE(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.NUMBER,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.NUMBER,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call dbo.LosTrnLoanDetail_GetAssetCostLoanToValue(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call dbo.LosTrnLoanDetail _GetAssetCostLoanToValue(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,prospectNo));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(1);
				if(parameterDto.getParameterValue()!=null)
				{
					assetCost =  parameterDto.getParameterValue().toString();
				}
				else
				{
					assetCost =  "0";
				}
				parameterDto = (ParameterDTO)arrParameter.get(2);
				if(parameterDto.getParameterValue()!=null)
				{
					loanToValue =  parameterDto.getParameterValue().toString();
				}
				else
				{
					loanToValue = "0";
				}
			assetCostAndLoanToValue=""+assetCost + "~" +loanToValue;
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
		}
		log.info("End"); 
		return assetCostAndLoanToValue;
	}
	
	
	public static Collection getListCollection(int prospectId,Map dbConnectionMap)
	{
		log.info("Start"); 
		//log.debug("getListCollection - Parameter : \r\n                                                                            1. prospectId = "+prospectId+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();
		Collection creditDecisionArrayList= new ArrayList();
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		CreditDecisionDTO creditDecisionDTO = new CreditDecisionDTO();
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call Pkg_Los_Trn_Creditdecision.GETLISTOFRECORDS(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));			
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call QC_LOS_FINAL.DBO.LosTrnCreditDecision_GetListOfRecords(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"RESULTSET",java.sql.Types.VARCHAR,"1"));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call Pkg_Los_Trn_Creditdecision.GETLISTOFRECORDS(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",java.sql.Types.INTEGER,prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",java.sql.Types.VARCHAR,null));
		}
		try
		{
			dal.processSPROC(procName, arrParameter,dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(1);
			ArrayList list=(ArrayList)parameterDto.getParameterValue();
			Iterator itr = list.iterator();
			Map resultSetMap = null;
			if(itr!=null)
			{
				while(itr.hasNext())
				{
					creditDecisionDTO = new CreditDecisionDTO();
					resultSetMap=(Map)itr.next();
			
					if(resultSetMap.get("CREDITDECISIONID") != null)
					{
						creditDecisionDTO.setCreditDecisionId(resultSetMap.get("CREDITDECISIONID").toString());
						
					}
					if(resultSetMap.get("CREDITDECISIONPROSPECTID") != null)
					{
						creditDecisionDTO.setCreditDecisionProspectId(resultSetMap.get("CREDITDECISIONPROSPECTID").toString());
						
					}
					if(resultSetMap.get("SANCTIONEDAMOUNT") != null)
					{
						creditDecisionDTO.setSanctionedAmount(resultSetMap.get("SANCTIONEDAMOUNT").toString());
					}
					if(resultSetMap.get("CREDITDECISIONVALUE") != null)
					{
						creditDecisionDTO.setCreditDecisionValue(resultSetMap.get("CREDITDECISIONVALUE").toString());
					}
					if(resultSetMap.get("DECISIONDATETIME") != null)
					{
						creditDecisionDTO.setDecisionDateTime(resultSetMap.get("DECISIONDATETIME").toString());
					}
					if(resultSetMap.get("DECISIONBY") != null)
					{
						creditDecisionDTO.setDecisionBy(resultSetMap.get("DECISIONBY").toString());
					}
					
					if(resultSetMap.get("REMARKS") != null)
					{
						creditDecisionDTO.setRemark(resultSetMap.get("REMARKS").toString());
					}
					if(resultSetMap.get("CREDITREJECTCODE") != null)
					{
						creditDecisionDTO.setCreditRejectCode(resultSetMap.get("CREDITREJECTCODE").toString());
					}
					if(resultSetMap.get("CREATEDBY") != null)
					{
						creditDecisionDTO.setCreatedBy(resultSetMap.get("CREATEDBY").toString());
					}
					if(resultSetMap.get("CREATED_DATETIME") != null)
					{
						creditDecisionDTO.setCreatedDateTime(resultSetMap.get("CREATED_DATETIME").toString());
						
					}
					if(resultSetMap.get("UPDATEBY") != null)
					{
						creditDecisionDTO.setUpdatedBy(resultSetMap.get("UPDATEBY").toString());
					}
					if(resultSetMap.get("UPDATE_DATETIME") != null)
					{
						creditDecisionDTO.setUpdatedDateTime(resultSetMap.get("UPDATE_DATETIME").toString());
					}
					if(resultSetMap.get("STATUS") != null)
					{
						creditDecisionDTO.setStatus(resultSetMap.get("STATUS").toString());
					}
					if(resultSetMap.get("CREDITREJECTNAME") != null)
					{
						creditDecisionDTO.setCreditRejectName(resultSetMap.get("CREDITREJECTNAME").toString());
					}
					if(resultSetMap.get("CREATEDBY_NAME") != null)
					{
						creditDecisionDTO.setCreatedByName(resultSetMap.get("CREATEDBY_NAME").toString());
					}
					
					if(resultSetMap.get("UPDATEDBY_NAME") != null)
					{
						creditDecisionDTO.setUpdateByName(resultSetMap.get("UPDATEDBY_NAME").toString());
					}
					
					if(resultSetMap.get("AMOUNT") != null)
					{
						creditDecisionDTO.setCreditDecisionValue(resultSetMap.get("AMOUNT").toString());
					}
					if(resultSetMap.get("DISBURSALDATE") != null)
					{
						creditDecisionDTO.setDecisionDateTime(resultSetMap.get("DISBURSALDATE").toString());
					}
					if(resultSetMap.get("CREDITREJECTNAME") != null)
					{
						creditDecisionDTO.setCreditRejectName(resultSetMap.get("CREDITREJECTNAME").toString());
					}	
					if(resultSetMap.get("CREDITDECISIONSTATUS") != null)
					{
						creditDecisionDTO.setCreditDecisionStatus(resultSetMap.get("CREDITDECISIONSTATUS").toString());
					}
					if(resultSetMap.get("CREDITDECISIONSTATUSNAME") != null)
					{
						creditDecisionDTO.setCreditDecisionStatusName(resultSetMap.get("CREDITDECISIONSTATUSNAME").toString());
					}
					creditDecisionArrayList.add(creditDecisionDTO);
					
				}	
			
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
		}
		log.info("End");
		return creditDecisionArrayList;
	}
	
	/* these changes for the DEMO to implementation of MultiLavel Credit Approval  done by Ambar Gupta date 11 April 2012*/
	public Map getListCrlevel(String prospectID, String userId,String entityId,Map dbConnectionMap)
	{
		log.info("Start" );
		//log.debug("Parameter : \r\n                                                                            1. prospectID = "+prospectID+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		String procName=null;
		ParameterDTO parameterDto = null;
		Map crLavel = new HashMap() ;
		//Map returnMap =new HashMap();
		String sDataArr[][]=null;
		
		int parameterCount=0;
		DAL dal=new DAL();
		ArrayList arrParameter=new ArrayList();
		
		   if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		  {
			  procName="{ call dbo.LOSCREDITDECISON_GETAPPROVALOFFICERDTL(?,?,?,?,?)}";
			  
			  arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+prospectID));
			  arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+userId));
			  arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			  arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			  arrParameter.add(new ParameterDTO(++parameterCount,"RESULTSET",java.sql.Types.VARCHAR,5));
		  }
		   /* change for the DEMo done by Ambar Gupta  */
		  else if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		  { 
              procName="{call QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_GETAPPROVAL_OFFICERDTL(?,?,?,?,?,?)}";
			  
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectID));
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+userId));
			  arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			  arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			  arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+entityId));
			   
		  
		  }
			   
		try
		{    
			dal.processSPROC(procName, arrParameter,dbConnectionMap);
			
				  parameterDto = (ParameterDTO)arrParameter.get(2); 
				if(parameterDto.getParameterValue().toString().equals("S"))
				{   
					int i=0;
					parameterDto = (ParameterDTO)arrParameter.get(4);
					ArrayList list=(ArrayList)parameterDto.getParameterValue();
					Iterator itr = list.iterator();
					sDataArr=new String[list.size()][12];
					 
					if(itr!=null)
					{   
						while(itr.hasNext())
						{
							Map map=(Map)itr.next();
							if(map.get("DROPDOWNCODE")!=null)
							{
							 sDataArr[i][0]= (String)map.get("DROPDOWNCODE");
							}
							if(map.get("DROPDOWNVALUE")!=null)
							{
							 sDataArr[i][1]= (String)map.get("DROPDOWNVALUE");
							}
							if(map.get("DROPDOWNSAVEDVALUE")!=null)
							{
							 sDataArr[i][2]= (String)map.get("DROPDOWNSAVEDVALUE");
							}
							if(map.get("REJECTCODE")!=null)
							{
							 sDataArr[i][3]= (String)map.get("REJECTCODE");
							}
							if(map.get("REJECTVAL")!=null)
							{
							 sDataArr[i][4]= (String)map.get("REJECTVAL");
							}
							if(map.get("REJECTCODESAVEDVALUE")!=null)
							{
							 sDataArr[i][5]= (String)map.get("REJECTCODESAVEDVALUE");
							}
							if(map.get("REMARKS")!=null && map.get("REMARKS")!="null")
							{
							 sDataArr[i][6]= (String)map.get("REMARKS");
							}
							else
							{
								sDataArr[i][6] = "";	
							}
							if(map.get("LINESTATUS")!=null)
							{
							 sDataArr[i][7]= (String)map.get("LINESTATUS");
							}
							if(map.get("SNO")!=null)
							{
							 sDataArr[i][8]= (String)map.get("SNO");
							}
							if(map.get("DECISONDATE")!=null && map.get("DECISONDATE")!="null")
							{
							 sDataArr[i][9]= (String)map.get("DECISONDATE");
							}
							else
							{
								sDataArr[i][9] = "";
							}
							//Added bt Tarun
							if(map.get("DROPDOWNSAVEDCODE")!=null)
							{
								sDataArr[i][10]=(String)map.get("DROPDOWNSAVEDCODE");
							}
							//End of added bt Tarun
							// 1.0.0.6 start
							if(map.get("LINELABEL")!=null)
							{
							 sDataArr[i][11]= (String)map.get("LINELABEL");
							}
							// 1.0.0.6 end
							
							++i;
							//map = null;
						}
						crLavel.put("data", sDataArr);
						
				    }
					
				}
		}
 
		catch (DBConnectionException dce) 
		{
			log.error("DBConnectionException - "+dce.getMessage());
		}
		catch (Exception e) 
		{
			log.error("Exception - "+e.getMessage());
		}
		 log.info("End" );
		     return crLavel;
		  
	}
	
	/* these changes for the DEMO to open CreditOfficer Sheet   done by Ambar Gupta date 11 April 2012*/
	public Collection getCrOfficerHistory(CrofficerLavel crDto ,String entityId,Map dbConnectionMap)
	{
		log.info("Start" );
		DAL dal=new DAL();
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		CrofficerLavel crdto =null;
		Collection colCrLavel =null;
		ParameterDTO parameterDto = null;
		
		if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call QC_LOS_FINAL.DBO.LOSCREDITDECISON_GETAPPROVALOFFICERHIST(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,crDto.getProspectId()));
			arrParameter.add(new ParameterDTO(++parameterCount,"RESULTSET",java.sql.Types.VARCHAR,"1"));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_GETAPPROVALOFFICERHIST(?,?,?)}";  // change  are required for oracle Demo 
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,crDto.getProspectId()));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,entityId));
			
		}
			
		
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(1);
			ArrayList list=(ArrayList)parameterDto.getParameterValue();
			Iterator itr=null;
			if(list!=null)
			{
				itr = list.iterator();
			}
			Map resultSetMap = null;
			if(itr!=null)
			{
				colCrLavel =new ArrayList();
				while(itr.hasNext())
				{
					crdto = new CrofficerLavel();
					resultSetMap=(Map)itr.next();
					crdto.setAction((String)resultSetMap.get("ACTION"));
					crdto.setActionDate((String)resultSetMap.get("APPROVALDATE"));
					crdto.setAprovelavel((String)resultSetMap.get("APPROVELEVEL"));
					crdto.setUser((String)resultSetMap.get("USER"));
					crdto.setRemark((String)resultSetMap.get("REMARKS"));
					colCrLavel.add(crdto);
				}	
			}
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
		
		return colCrLavel;
	}
	
	
	

	public static ReturnParamDTO creditDecisionInsertUpdate(CreditDecisionDTO creditDecisionDTO,Map dbConnectionMap)
	{
		log.info("Start");
		//log.debug("creditDecisionInsertUpdate - Parameter : \r\n                                                                            1. creditDecisionDTO = ("+creditDecisionDTO.getAllProperty()+"); \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		Connection connection=null;
		
		DAL dal=new DAL();
		ReturnParamDTO returnDto=new ReturnParamDTO();
    	int parameterCount=0;
		ArrayList arrParameter=new ArrayList();		
		String procName=null;
		String strReturn = "";
		String str="";
		String strMessage = "";
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			    procName="{call QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_CREDITDECISION_TRANSACTION(?,?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?,?, ?,?,?)}";	//1.0.0.13 	 	
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getCreditDecisionId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getCreditDecisionProspectId()));
			 	//arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.INTEGER,creditDecisionDTO.getCreditDecisionLevelId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getSanctionedAmount()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getCreditDecisionValue()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getDecisionDateTime()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getDecisionBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getRemark()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getCreditRejectCode()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getCreatedBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getCreatedDateTime())); // 10
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getUpdatedBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getUpdatedDateTime()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getStatus()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getFlag()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getCreditDecisionStatus()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getBranchId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getSchemeId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getNpaStage())); 
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,null));// 21
			 	
			 	/* these changes for the Oracle Demo done by Ambar Gupta  for save Credit Detail date 11 April 2012 */
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsCreditBreau()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsCreditBreauCCL()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsResdFI()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsResdFICCL()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsContGency()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsIncDisbEMI()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsIIRCap()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsEmiElgbl()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsElegbleLoan()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsRoundOFF()));     // 30
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsActionByCRO()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsCRRemark()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsSNo()));  
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsRejectCode()));  // 34
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsDecisonDate()));  // 35
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsSplTrmsCond())); // 36
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getHdn_sanctionDetails())); // 36
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsChannelType()));  
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsChannelName())); 
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getsAgentName())); 
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getEntityId()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getDm_actualPODate()));  
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getDm_mailPOTo())); 
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getDm_mailPOCC())); 
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getDm_expectedDeliveryDate()));
				//1.0.0.9 add start
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getLimitEditFlag()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getHid_limitId()));
				//1.0.0.9 add end
				//1.0.0.10 add start
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getSdAmtExemptFlg()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getSdExemptReason()));
				//1.0.0.10 add end
				//Start 1.0.0.10
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getBeneAuthExemptflgTemp()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getBeneAuthExemptReason()));
				//End 1.0.0.10
			    //start 1.0.0.12
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getLeiReasonFlag()));
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getLeiReason()));
				//end 1.0.0.12
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getPoLoiStr()));  //1.0.0.13 PC_VENDOR_PO_DTLS
		  }
		  else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		  {
			procName="{call dbo.lostrncreditdecision_prcreditdecisiontransaction(?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?, ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
			    arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionProspectId()));
			 	//arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.INTEGER,creditDecisionDTO.getCreditDecisionLevelId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getSanctionedAmount()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionValue()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getDecisionDateTime()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getDecisionBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getRemark()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditRejectCode()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreatedBy()));
			    arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreatedDateTime())); // 10
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getUpdatedBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getUpdatedDateTime()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getStatus()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getFlag()));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionStatus()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getBranchId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getSchemeId()));
			    arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getNpaStage()));   // 20
			
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsCreditBreau()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsCreditBreauCCL()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsResdFI()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsResdFICCL()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsContGency()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsIncDisbEMI()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsIIRCap()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsEmiElgbl()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsElegbleLoan()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsRoundOFF()));     // 30
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsActionByCRO()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsCRRemark()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsSNo()));  
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsRejectCode()));  // 34
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsDecisonDate()));  // 35
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getsSplTrmsCond())); // 36
			
			
			  
		  }
		  else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		  {
			  	procName="{call dbo.lostrncreditdecision_prcreditdecisiontransaction(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
			  	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionProspectId()));
			 	//arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.INTEGER,creditDecisionDTO.getCreditDecisionLevelId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getSanctionedAmount()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionValue()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getDecisionDateTime()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getDecisionBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getRemark()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditRejectCode()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreatedBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreatedDateTime()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getUpdatedBy()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getUpdatedDateTime()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getStatus()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getFlag()));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getCreditDecisionStatus()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getBranchId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getSchemeId()));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,creditDecisionDTO.getNpaStage()));
			  
		  }
		try
		{
			connection=DBConnection.getConnection(dbConnectionMap);
			connection.setAutoCommit(false);
			dal.processSPROC(procName, arrParameter,dbConnectionMap,connection);
			
			parameterDto = (ParameterDTO)arrParameter.get(14);
			strReturn =(String)parameterDto.getParameterValue();
			parameterDto = (ParameterDTO)arrParameter.get(15);
			strMessage = (String)parameterDto.getParameterValue();
			returnDto.setMessage(strMessage);
			returnDto.setStatus(strReturn);
			returnDto.setReturnParameter(str);
			if(strReturn.equals("S"))
			{
				DBConnection.commitTransaction(connection);
				
			}
			else
			{
				log.error("processSPROC - FAIL:");
				log.error("processSPROC - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
				DBConnection.rollbackTransaction(connection);
				
			}
			

        }
		catch (DBConnectionException dce) 
		{
			DBConnection.rollbackTransaction(connection);
			log.error("DBConnectionException - FAIL:");
			log.error("DBConnectionException - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("DBConnectionException - "+dce.getMessage());
		}
		catch (SQLException sqle) 
		{
			DBConnection.rollbackTransaction(connection);
			log.error("SQLException - FAIL:");
			log.error("SQLException - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("SQLException - "+sqle.getMessage());
		}
		catch (Exception e) 
		{
			DBConnection.rollbackTransaction(connection);
			log.error("Exception - FAIL:");
			log.error("Exception - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("Exception - "+e.getMessage());
		}
		
		finally
		{
			DBConnection.closeConnection(connection);
		}
		log.info("End");
		return returnDto;
	}
	public String checkNegitive(String Id,String entityId, Map dbConnectionMap)
	{
		log.info("Start");
		//log.debug("checkNegitive - Parameter : \r\n                                                                            1. prospectId = "+prospectId+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();
    	String verificationNegitive = "";
    	String loanToValue = "";
    	String assetCostAndLoanToValue = "";
    	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call Pkg_Los_Trn_Verification.GetListOfRejectRecords(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+Id));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+entityId));
			
			
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call dbo.LosTrnVerification_GetListOfRejectRecords(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+Id));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call dbo.LosTrnVerification_GetListOfRejectRecord(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+Id));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
		
		}
		try
		{
				dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(1);
				if(parameterDto.getParameterValue()!=null)
				{
					verificationNegitive =  parameterDto.getParameterValue().toString();
				}
				else
				{
					verificationNegitive =  "";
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
		}
		log.info("End");
		return verificationNegitive;
	}
	
	
	public String getSanctionedAmtFromProsDtl(String Id,String entityId, Map dbConnectionMap)
	{
		log.info("Start");
		//log.debug("getSanctionedAmtFromProsDtl - Parameter : \r\n                                                                            1. prospectId = "+prospectId+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();   	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String sanctionAmt ="0";
		String sCamFlag ="Y";
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			/*change forthe Oracle Demo  done by Ambar Gupta adding one parameter  in Procedure*/
			/* these code are commented by Ambar For Demo 
			 * procName="{call Pkg_Los_Trn_Creditdecision.GETPROSPECTINCDTLSANCTIONAMT(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			*/
			procName="{call QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_GetIncDtlSanAmt(?,?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+Id));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+entityId));
			
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call dbo.LosTrnCreditdecision_GetProspectIncDtlSanctionAmt(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+Id));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call Pkg_Los_Trn_Creditdecision.GETPROSPECTINCDTLSANCTIONAMT(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+Id));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
		
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(1);
				if(parameterDto.getParameterValue()!=null)
				{
					sanctionAmt =  parameterDto.getParameterValue().toString();
				
			}
			parameterDto = (ParameterDTO)arrParameter.get(2);
			if(parameterDto.getParameterValue()!=null)
			{
				sCamFlag =  parameterDto.getParameterValue().toString();
				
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
		}
		log.info("End");
		return sanctionAmt+"#"+sCamFlag;
	}
	/* these changes for the DEMO to open Observation sheet  done by Ambar Gupta date 11 April 2012*/
	public Map openObservationSheet(String sPropsID, String sEmpType,Map dbConnectionMap)
	{
	
		Map returnMap=new HashMap();
		log.info("start");
		DAL dal=new DAL();   	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();		
		String sanctionAmt ="";
		String procName=null;
		ParameterDTO parameterDto = null;
		String sDataArr[][]=null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call QC_LOS_FINAL.DBO.PkgLosTrnPersonalDiscussion_PrGetObservationSheet(?,?,?,?,?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,sPropsID));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,sEmpType));
			arrParameter.add(new ParameterDTO(++parameterCount,"RESULTSET",java.sql.Types.VARCHAR,"3"));
			arrParameter.add(new ParameterDTO(++parameterCount,"RESULTSET",java.sql.Types.VARCHAR,"4"));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
		}
		/* these changes for the DEMO to add Observation sheet  done by Ambar Gupta date 11 April 2012*/
		else if (dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call QC_LOS.Pkg_Los_TrnPersonalDiscussion.PrGetObservationSheet(?,?,?,?,?,?,?)}";  
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,sPropsID));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,sEmpType));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			
		}
		try
		{
			//	int iTotGrading=0;
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(4);
			if(("S").equals(parameterDto.getParameterValue()))
			{
				int i=0;
				CreditDecisionDTO dto=new CreditDecisionDTO();
				parameterDto=(ParameterDTO)arrParameter.get(3);
				ArrayList list=(ArrayList)parameterDto.getParameterValue();
				sDataArr=new String[list.size()][2];
				Iterator itr=list.iterator();;
				while(itr.hasNext()){
					Map map=(Map)itr.next();
					sDataArr[i][0]=map.get("ATTRIBUTE").toString();
					sDataArr[i][1]=map.get("ATTRIBUTEID").toString() + "#" + 
					map.get("REMARKS") + "#" + 
					map.get("GRADING");
					//iTotGrading +=Integer.valueOf(map.get("GRADING").toString());
					++i;
				}
				parameterDto=(ParameterDTO)arrParameter.get(2);
				list=new ArrayList();
				list=(ArrayList)parameterDto.getParameterValue();
				itr=list.iterator();;
				while(itr.hasNext()){
					Map map=(Map)itr.next();
					dto.setsTotScore((String)map.get("TOTALSCORE"));
					dto.setsRemark((String)map.get("REMARKS"));
					dto.setsRecommeded((String)map.get("RECOMMENDED"));
					dto.setsCrOfficer((String)map.get("CONAME"));
					dto.setsPlace((String)map.get("OBSERVATIONPLACE"));
					if(map.get("OBSERVATIONDATE")==null)
						dto.setsDate("");
					else
						dto.setsDate(map.get("OBSERVATIONDATE").toString());
			
					if(map.get("OBSERVATIONTIME")==null)
						dto.setsTiming("");
					else
						dto.setsTiming(map.get("OBSERVATIONTIME").toString());
				}
				returnMap.put("Data", sDataArr);
				returnMap.put("status", "S");
				//	returnMap.put("totGrading", iTotGrading);
				returnMap.put("dto", dto);
			}else if(("F").equals(parameterDto.getParameterValue())){   
				returnMap.put("status", "F");
				parameterDto=(ParameterDTO)arrParameter.get(6);
				returnMap.put("message", parameterDto.getParameterValue());
		}
		
		}
		catch(Exception mnc)
		{
			mnc.printStackTrace();
			returnMap.put("status", "F");
			returnMap.put("message", "System Error");
			log.error("Exception-"+mnc.getMessage());
		}
		log.info("End");
		return returnMap;
	}
	
	/* these changes for the DEMO to save Observation sheet  done by Ambar Gupta date 11 April 2012*/
	public String saveObservationSheet(CreditDecisionDTO dto,Map dbConnectionMap){

		String sReturnStr="";
		log.info("start");
		DAL dal=new DAL();   	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String sanctionAmt ="";
		String procName=null;
		ParameterDTO parameterDto = null;
		String sDataArr[][]=null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call QC_LOS_FINAL.DBO.PkgLosTrnPersonalDiscussion_PrSetObservationSheet(?,?,?,?,?," +
			" ?,?,?,?,?," +
			" ?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsProspectID()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsEmpType()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getObs_hiddata()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsTotScore()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsRemark()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsRecommeded()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsCrOfficer()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsPlace()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsDate()));
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,dto.getsTiming()));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));  
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));  
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));    

		}
		/* these changes for the DEMO done by Ambar Gupta for Observation sheet Save*/
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call QC_LOS.Pkg_Los_TrnPersonalDiscussion.PrSetObservationSheet(?,?,?,?,?," +
			" ?,?,?,?,?," +
			" ?,?,?)}";   
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsProspectID()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsEmpType()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getObs_hiddata()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsTotScore()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsRemark()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsRecommeded()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsCrOfficer()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsPlace()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsDate()));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsTiming()));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));  
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));  
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));    

			
		}
		try{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(10);
			sReturnStr=((ParameterDTO)arrParameter.get(10)).getParameterValue() +"#" + 
			((ParameterDTO)arrParameter.get(11)).getParameterValue() + "#" +
			((ParameterDTO)arrParameter.get(12)).getParameterValue();

		}catch(Exception mnc){
			mnc.printStackTrace();
			sReturnStr="F" +"#" + "0" + "#" + "SystemError";
				}
		log.info("End");
		return sReturnStr;
				}
	/* these changes for the DEMO to Save Cam DETAIL  done by Ambar Gupta date 11 April 2012*/
	public Object[] showCAMData(CreditDecisionDTO dto,Map dbConnectionMap) throws Exception
	{
		log.info("start");
		Object[] returnArr=new Object[6];
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		StringBuilder procName=new StringBuilder("QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_CREDITDECISION_GETCAMDETAIL"); 
		procName=addParamToProc(procName, 7);
		ParameterDTO parameterDto = null;
		String sDataArr[][]=null;
		
		arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getsProspectID()));
		arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
		arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); // Flag Status
		arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null)); // Code
		arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));// Message
		arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));// Message
		arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,dto.getEntityId()));// EntityID

		new DAL().processSPROC(procName.toString(), arrParameter, dbConnectionMap);
		returnArr[1]=((ParameterDTO)arrParameter.get(2)).getParameterValue();//Flag
		returnArr[2]=((ParameterDTO)arrParameter.get(3)).getParameterValue(); // CODE
		returnArr[3]=((ParameterDTO)arrParameter.get(4)).getParameterValue(); // Message
		if(("S").equals(returnArr[1]) && ("SUCCESS").equals(returnArr[3])){
			ArrayList arrList=(ArrayList)((ParameterDTO)arrParameter.get(1)).getParameterValue();
			if(arrList!=null && arrList.size()>0){
				Iterator itr=arrList.iterator();
				HashMap resultSetMap=null;
				while(itr.hasNext()){
					resultSetMap=(HashMap)itr.next();
					hConvertZeroToBlank(resultSetMap);
					dto.setsNameOfSecEmp((String)resultSetMap.get("NAMEOFSECEMP"));   
					dto.setsLoanAmt((String)resultSetMap.get("LOANAMT"));    
					dto.setsTenor((String)resultSetMap.get("TENOR"));          
					dto.setsChannelType((String)resultSetMap.get("CHANNELTYPE"));    
					dto.setsChannelName((String)resultSetMap.get("CHANNELNAME"));    
					dto.setsAgentName((String)resultSetMap.get("AGENTNAME"));      
					dto.setsDateOfPD((String)resultSetMap.get("DATEOFPD"));       
					dto.setsEmpTypeCAM((String)resultSetMap.get("EMPTYPECAM"));        
					dto.setsEstmdPropCost((String)resultSetMap.get("ESTMDPROPCOST"));  
					dto.setsEstmdMrgnMoney((String)resultSetMap.get("ESTMDMRGNMONEY")); 
					dto.setsEstmdLtv((String)resultSetMap.get("ESTMDLTV"));       
					dto.setsCreditBreau((String)resultSetMap.get("CREDITBREAU"));    
					dto.setsCreditBreauCCL((String)resultSetMap.get("CREDITBREAUCCL")); 
					dto.setsGradingScore((String)resultSetMap.get("GRADINGSCORE"));   
					dto.setsResdFI((String)resultSetMap.get("RESDFI"));         
					dto.setsResdFICCL((String)resultSetMap.get("RESDFICCL"));      
					dto.setsIncGrossTTL((String)resultSetMap.get("INCGROSSTTL"));    
					dto.setsExpBuss((String)resultSetMap.get("EXPBUSS"));        
					dto.setsEmiBuss((String)resultSetMap.get("EMIBUSS"));        
					dto.setsIncNet((String)resultSetMap.get("INCNET"));         
					dto.setsExpHL((String)resultSetMap.get("EXPHL"));          
					dto.setsEMIPersLoan((String)resultSetMap.get("EMIPERSLOAN"));    
					dto.setsSurplusAssd((String)resultSetMap.get("SURPLUSASSD"));    
					dto.setsIncClbdFamily((String)resultSetMap.get("INCCLBDFAMILY"));  
					dto.setsSurplusTTL((String)resultSetMap.get("SURPLUSTTL"));     
					dto.setsContGency((String)resultSetMap.get("CONTGENCY"));      
					dto.setsIncDisbEMI((String)resultSetMap.get("INCDISBEMI"));     
					dto.setsIIRCap(setBigDecimal((String)resultSetMap.get("IIRCAP")));
					if(("").equals(dto.getsIIRCap()))
						dto.setsIIRCap("0.00");
					dto.setsEmiElgbl((String)resultSetMap.get("EMIELGBL"));       
					dto.setsElegbleLoan((String)resultSetMap.get("ELEGBLELOAN"));    
					dto.setsRoundOFF((String)resultSetMap.get("ROUNDOFF"));       
					dto.setsActionByCRO((String)resultSetMap.get("ACTIONBYCRO"));    
					dto.setsCRRemark((String)resultSetMap.get("CRREMARK"));
					dto.setsHidRoi((String)resultSetMap.get("RATEOFINTEREST"));
					dto.setsEstmdLtv((String)resultSetMap.get("ESTLTVPER"));
					dto.setsEstmdMrgnMoney((String)resultSetMap.get("ESTMARMONEY"));
					dto.setsSplTrmsCond((String)resultSetMap.get("SPECIALTERMSANDCONDITION"));
					if(resultSetMap.get("CIBIL_SCORE")!=null)
					{
						dto.setCibilScore(resultSetMap.get("CIBIL_SCORE").toString());			
						}
					returnArr[5]=(String)resultSetMap.get("CREDITDECISIONSTATUS");  // ravi
						returnArr[0]=dto;
						//returnArr[5]=crDecisionStatus;
						
		}
		}
			ArrayList documentListCollection = new ArrayList();
			
			ArrayList arrList2=(ArrayList)((ParameterDTO)arrParameter.get(5)).getParameterValue();
			if(arrList2!=null && arrList2.size()>0){
				Iterator itr1=arrList2.iterator();
				HashMap resultSetMap1=null;
				while(itr1.hasNext()){
					resultSetMap1=(HashMap)itr1.next();
					hConvertZeroToBlank(resultSetMap1);
					DocumentEntryDTO documentEntryDTO = new DocumentEntryDTO();
					documentEntryDTO.setColDocId(resultSetMap1.get("ID").toString());   
					documentEntryDTO.setColRemarks(resultSetMap1.get("TERMS").toString());
					documentListCollection.add(documentEntryDTO);
		}
				returnArr[4]=documentListCollection;
		}
			
		}else if(("F").equals(((ParameterDTO)arrParameter.get(2)).getParameterValue())){
			returnArr[1]="F";//Flag
			returnArr[2]=((ParameterDTO)arrParameter.get(3)).getParameterValue(); // CODE
			returnArr[3]=((ParameterDTO)arrParameter.get(4)).getParameterValue(); // Message
		}
		else{
			returnArr[1]="F";//Flag
			returnArr[2]="00";// CODE
			returnArr[3]="Undefiend Exception In Procedure Execution"; // Message
		}
		log.info("end");
		return returnArr;
	}
	private static StringBuilder addParamToProc(StringBuilder sProc,int iNumOfParam){
		//log.info("start");
		sProc=new StringBuilder("{call ").append(sProc).append("(");
		for(int m=0; m<iNumOfParam; m++)
			sProc.append(" ?,");
		sProc.deleteCharAt(sProc.lastIndexOf(","));
		sProc.append(")").append("}");
		//log.info("end");
		return sProc;
	}
	private static void hConvertZeroToBlank(HashMap resultHashMap){
		//log.info("start");
		Iterator itr=resultHashMap.keySet().iterator();
		while(itr.hasNext()){
			String sKey=(String)itr.next();
			String sValue=(String)resultHashMap.get(sKey);
			if(!sKey.equals("") && (sValue==null || sValue.equals("NULL") || sValue.equals("0") || sValue.equals("0.0") || sValue.equals("0.00"))){
				sValue="";
				resultHashMap.put(sKey, sValue);
			}
		}
		//log.info("end");
	}
	private static String setBigDecimal(String sStr){
		//log.info("start");
		if(sStr!=null && !sStr.equals(""))
			return new BigDecimal(sStr).toString();
		//log.info("End");
		return sStr;
	}
	public CreditDecisionForm getEquityApprovalAmt(CreditDecisionForm creditDecisionForm,int prospectId, Map dbConnectionMap)
	{
		log.info("Start");
	//	log.debug("Parameter : \r\n                                                                            1. prospectId = "+prospectId+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();   	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();		
		String equityAmt ="";
		String equityDate="";
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call Pkg_Los_Trn_Creditdecision.GETEQUITYAPPROVALAMT(?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call dbo.LosTrnCreditdecision_GetProspectIncDtlSanctionAmt(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call Pkg_Los_Trn_Creditdecision.GETPROSPECTINCDTLSANCTIONAMT(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
		
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(1);
				if(parameterDto.getParameterValue()!=null)
				{
					creditDecisionForm.setSanctionedAmount(parameterDto.getParameterValue().toString());
				}
				parameterDto = (ParameterDTO)arrParameter.get(2);
				if(parameterDto.getParameterValue()!=null)
				{
					creditDecisionForm.setDecisionDateTime(parameterDto.getParameterValue().toString());
				}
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
		return creditDecisionForm;
	}
	public HashMap getValidateCustomerLimitApproval(String customerLImitId,String disStatus, Map dbConnectionMap)
	{
		log.info("Start");
		//log.debug("Parameter : \r\n      2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
		DAL dal=new DAL();   	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();		
		String equityAmt ="";
		String equityDate="";
		String procName=null;
		ParameterDTO parameterDto = null;
		HashMap resultSet= new HashMap();
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call PKG_LOS_CUSTOMER_LIMIT.PR_VALIDATE_CUSTOMER_LIMIT(?,?,?,?,?,?,?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,customerLImitId));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,null));
            arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,disStatus));
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		{
			procName="{call dbo.LosTrnCreditdecision_GetProspectIncDtlSanctionAmt(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+customerLImitId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.VARCHAR,null));
			
		}
		else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		{
			procName="{call Pkg_Los_Trn_Creditdecision.GETPROSPECTINCDTLSANCTIONAMT(?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+customerLImitId));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.NUMERIC,null));
		
		}
		try
		{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(6);
				if(parameterDto.getParameterValue()!=null)
				{
					resultSet.put("status",parameterDto.getParameterValue().toString());
				}
				parameterDto = (ParameterDTO)arrParameter.get(7);
				if(parameterDto.getParameterValue()!=null)
				{
					resultSet.put("msg",parameterDto.getParameterValue().toString());
				}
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
		return resultSet;
	}
	public  HashMap getdmSanctionDetail(String prospectId,String entityId,String userId,Map dbConnectionMap)
	{
		log.info("Start" );
		ResultSet rs = null;
		ArrayList termsAndCondtionList= new ArrayList();
		HashMap sanctionInfoMap= new HashMap();
		CreditDecisionDTO creditDecisionDTO=null;
		ArrayList arrParameter=new ArrayList();	
		int parameterCount=0;
		DAL dal=new DAL();
		ParameterDTO parameterDto = null;
		ParameterDTO parameterDto1=null;
		String sanctionedDate=null;
		Collection masterCollection=null;
		String dateAmount =null;
		String procName=null;
		ArrayList poLOiList=null; //1.0.0.13
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		  {
			    procName="{call QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_GET_DM_SANCTION_DTLS(?,?,?,?,?,? ,?,?,?)}";//1.0.0.5 //1.0.0.13
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,prospectId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,entityId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));// 1.0.0.5
			 	arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,userId));
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null)); //1.0.0.13
			 		    
			 	
		  }
		  else if(dbConnectionMap.get("DB_SERVER").toString().equals("MSSQLSERVER"))
		  {
			  	procName="{call QC_LOS_FINAL.dbo.lostrndisbursal_getdisbursallist(?,?)}";
		 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,""+prospectId));
		 	arrParameter.add(new ParameterDTO(++parameterCount,"RESULTSET",java.sql.Types.VARCHAR,"1"));
				
			  
		  }
		  else if(dbConnectionMap.get("DB_SERVER").toString().equals("MYSQL"))
		  {
			  	procName="{call dbo.lostrndisbursal _getdisbursallist(?,?)}";
		 	arrParameter.add(new ParameterDTO(++parameterCount,"INPUT",java.sql.Types.VARCHAR,prospectId));
		 	arrParameter.add(new ParameterDTO(++parameterCount,"OUTPUT",java.sql.Types.INTEGER,null));
				
		  }
		try
		{
			dal.processSPROC(procName, arrParameter,dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(2);
			ArrayList list=(ArrayList)parameterDto.getParameterValue();
			if(list!=null && list.size()>0)  //1.0.0.8
			{
			Iterator itr = list.iterator();
			Map resultSetMap = null;
			masterCollection = new ArrayList();
			int count = 1;
			if(itr!=null)
			{
				while(itr.hasNext())
				{
					creditDecisionDTO = new CreditDecisionDTO();
					resultSetMap=(Map)itr.next();
					
					
					if(resultSetMap.get("FINANCE_AMOUNT") != null)
					{
						creditDecisionDTO.setDm_financeAmount(resultSetMap.get("FINANCE_AMOUNT").toString());
						
					}
					if(resultSetMap.get("TENOR_REQUESTED") != null)
					{
						creditDecisionDTO.setDm_tenor(resultSetMap.get("TENOR_REQUESTED").toString());
						
					}
					if(resultSetMap.get("EMAIL_PO_TO") != null)
					{
						creditDecisionDTO.setDm_mailPOTo(resultSetMap.get("EMAIL_PO_TO").toString());
						
					}
					if(resultSetMap.get("RELATIONSHIP_MANAGER") != null)
					{
						creditDecisionDTO.setDm_relationshipManager(resultSetMap.get("RELATIONSHIP_MANAGER").toString());
						
					}
					if(resultSetMap.get("PAYMENT_TO_DEALER") != null)
					{
						creditDecisionDTO.setDm_paymentTodealer(resultSetMap.get("PAYMENT_TO_DEALER").toString());
					}
				
					if(resultSetMap.get("EXPECTED_DT_OF_DELIVERY") != null)
					{
						creditDecisionDTO.setDm_expectedDeliveryDate(resultSetMap.get("EXPECTED_DT_OF_DELIVERY").toString());
					}
					
					if(resultSetMap.get("EMAIL_PO_TO_CC") != null)
					{
						creditDecisionDTO.setDm_mailPOCC(resultSetMap.get("EMAIL_PO_TO_CC").toString());
					}
					if(resultSetMap.get("CREDIT_PERIOD_IN_DAYS") != null)
					{
						creditDecisionDTO.setDm_creditPeriod(resultSetMap.get("CREDIT_PERIOD_IN_DAYS").toString());
					}
					if(resultSetMap.get("ACTUAL_PO_DATE") != null)
					{
						creditDecisionDTO.setDm_actualPODate(resultSetMap.get("ACTUAL_PO_DATE").toString());
					}
					if(resultSetMap.get("LEASE_BRANCH") != null)
					{
						creditDecisionDTO.setDm_branch(resultSetMap.get("LEASE_BRANCH").toString());
					}
					/*1.0.0.0.1 start*/
					if(resultSetMap.get("SHOW_PO") != null)
					{
						creditDecisionDTO.setShowPo(resultSetMap.get("SHOW_PO").toString());
					}
					/*1.0.0.0.1 end*/
					//1.0.0.9 add start
					if(resultSetMap.get("LIMIT_ID") != null) {
						creditDecisionDTO.setHid_limitId(resultSetMap.get("LIMIT_ID").toString());
					}
					if(resultSetMap.get("LIMIT_EDIT_FLAG") != null) {
						creditDecisionDTO.setLimitEditFlag(resultSetMap.get("LIMIT_EDIT_FLAG").toString());
					}
					if(resultSetMap.get("LIMIT_CODE") != null) {
						creditDecisionDTO.setLimitCode(resultSetMap.get("LIMIT_CODE").toString());
					}
					//1.0.0.9 add end
					//1.0.0.22 start
					if(resultSetMap.get("SD_EXEMPT_FLG") != null) {
						creditDecisionDTO.setSdExistFlg(resultSetMap.get("SD_EXEMPT_FLG").toString());
					}
					if(resultSetMap.get("SD_AMT_EXEMPT_FLG") != null) {
						creditDecisionDTO.setSdAmtExemptFlg(resultSetMap.get("SD_AMT_EXEMPT_FLG").toString());
					}
					if(resultSetMap.get("SD_AMT_EXEMPT_REASON") != null) {
						creditDecisionDTO.setSdExemptReason(resultSetMap.get("SD_AMT_EXEMPT_REASON").toString());
					}
					//Start by 1.0.0.10
					if(resultSetMap.get("BENEF_AUTH_SIGN_EXEMPT") != null) {
						creditDecisionDTO.setBeneAuthExemptflgTemp(resultSetMap.get("BENEF_AUTH_SIGN_EXEMPT").toString());
					}
					if(resultSetMap.get("BENEF_AUTH_SIGN_EXEMPT_REASON") != null) {
						creditDecisionDTO.setBeneAuthExemptReason(resultSetMap.get("BENEF_AUTH_SIGN_EXEMPT_REASON").toString());
					}
					if(resultSetMap.get("BENFICIARY_AUTH_SIGN_EXISTS") != null) {
						creditDecisionDTO.setBeneAuthSignflag(resultSetMap.get("BENFICIARY_AUTH_SIGN_EXISTS").toString());
					}
					//Start 1.0.0.11
					if(resultSetMap.get("IMPLANT") != null) {
						creditDecisionDTO.setDm_implant(resultSetMap.get("IMPLANT").toString());
					}
					//start by 1.0.0.12
					if(resultSetMap.get("LEI_EXEMPT") != null)
					{
						creditDecisionDTO.setLeiReasonFlag(resultSetMap.get("LEI_EXEMPT").toString());
						
					}
					if(resultSetMap.get("LEI_EXEMPT_REASON") != null)
					{
						creditDecisionDTO.setLeiReason(resultSetMap.get("LEI_EXEMPT_REASON").toString());
						
					}
					if(resultSetMap.get("LEI_EXISTS") != null)
					{
						creditDecisionDTO.setLeiExistsFlag(resultSetMap.get("LEI_EXISTS").toString());
						
					}
					//End by 1.0.0.12
					//End 1.0.0.11
					//End by 1.0.0.10
					//1.0.0.22 end
					//start 1.0.0.14
					if(resultSetMap.get("MLA_NUMBER") != null) {
						creditDecisionDTO.setMlaNumber(resultSetMap.get("MLA_NUMBER").toString());
					}
					if(resultSetMap.get("MLA_DATE") != null) {
						creditDecisionDTO.setMlaDate(resultSetMap.get("MLA_DATE").toString());
					}
					if(resultSetMap.get("FIXED_PRO_RATA_AMOUNT") != null) {
						creditDecisionDTO.setFixedProRataAmount(resultSetMap.get("FIXED_PRO_RATA_AMOUNT").toString());
					}
					if(resultSetMap.get("INTERIM_RENT_AMOUNT") != null) {
						creditDecisionDTO.setInterimRentAmount(resultSetMap.get("INTERIM_RENT_AMOUNT").toString());
					}
					if(resultSetMap.get("MLA_SPECIAL_CONDITIONS") != null) {
						creditDecisionDTO.setMlaSpecialConditions(resultSetMap.get("MLA_SPECIAL_CONDITIONS").toString());
					}
					if(resultSetMap.get("AUTHORIZED_PERSON_LESSEE") != null) {
						creditDecisionDTO.setAuthorizedPersonLessee(resultSetMap.get("AUTHORIZED_PERSON_LESSEE").toString());
					}
					if(resultSetMap.get("AUTHORIZED_PERSON_LESSOR") != null) {
						creditDecisionDTO.setAuthorizedPersonLessor(resultSetMap.get("AUTHORIZED_PERSON_LESSOR").toString());
					}
					if(resultSetMap.get("MLA_AGREEMENT_ID") != null) {
						creditDecisionDTO.setMlaAgreementId(resultSetMap.get("MLA_AGREEMENT_ID").toString());
					}
					//end 1.0.0.14
					sanctionInfoMap.put("sanctionInfo",creditDecisionDTO);
				}
			} 
			}
			
			parameterDto = (ParameterDTO)arrParameter.get(3);
			ArrayList list1=(ArrayList)parameterDto.getParameterValue();
			if(list1!=null && list1.size()>0)  //1.0.0.8
			{
			Iterator itr = list1.iterator();
			Map resultSetMap = null;
			
		
			if(itr!=null)
			{
				while(itr.hasNext())
				{
					creditDecisionDTO = new CreditDecisionDTO();
					resultSetMap=(Map)itr.next();
					
					
					if(resultSetMap.get("DESCRIPTION") != null)
					{
						creditDecisionDTO.setDm_termsAndCondition(resultSetMap.get("DESCRIPTION").toString());
						
					}
					
							
					
					termsAndCondtionList.add(creditDecisionDTO);
				}
			}
			}
			
			//start 1.0.0.13
			parameterDto = (ParameterDTO)arrParameter.get(8);
			poLOiList=(ArrayList)parameterDto.getParameterValue();
			sanctionInfoMap.put("PCUR_VENDOR_PO_DTLS", poLOiList);
			//end 1.0.0.13
			
			// 1.0.0.5 start
			String otherCondition=null;
			parameterDto = (ParameterDTO)arrParameter.get(6);
			if(parameterDto.getParameterValue()!=null) //end 1.0.0.13
			 otherCondition=parameterDto.getParameterValue().toString();
			sanctionInfoMap.put("otherCondition", otherCondition);
			// 1.0.0.5 end
			
			
			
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
	}
	  log.info("End" );
	  sanctionInfoMap.put("termsAndCondtionInfo", termsAndCondtionList);
	  return  sanctionInfoMap;
	}	
	
	
	
	
	 //  1.0.0.0.2 start 
	public String setDataForEmail(String prospectId,String entityId,String poTo,String poCc,Map dbConnectionMap){
		log.info("Start" );
		String sReturnStr="";
		//log.info("start");
		DAL dal=new DAL();   	
		int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
			procName="{call QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_SEND_EMAIL(?,?,?,?,?,?)}";
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",java.sql.Types.VARCHAR,prospectId));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",java.sql.Types.VARCHAR,entityId));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",java.sql.Types.VARCHAR,poTo));
			arrParameter.add(new ParameterDTO(++parameterCount,"IN",java.sql.Types.VARCHAR,poCc));
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",java.sql.Types.VARCHAR,null));  
			arrParameter.add(new ParameterDTO(++parameterCount,"OUT",java.sql.Types.VARCHAR,null));  
			    

		}
		
		try{
			dal.processSPROC(procName, arrParameter, dbConnectionMap);
			parameterDto = (ParameterDTO)arrParameter.get(4);
			 sReturnStr=(String)parameterDto.getParameterValue();
			 log.debug("message:"+sReturnStr);
		}catch(Exception mnc){
			log.error("Exception - FAIL:"+mnc.getMessage()+"message:"+sReturnStr);
			mnc.printStackTrace();
			sReturnStr=sReturnStr;
				}
		log.info("End");
		return sReturnStr;
				}
	
	 //  1.0.0.0.2 end 
	
/* ------------------------nishant start regarding lease cam cr 1.0.0.3 ----------------------------------------------------  */

	public Map saveLeaseCAMInfo(String customerLimitId,CreditDecisionDTO creditDecisionDTO, String entityId, String userId,String commentAndRecommends, Map dbConnectionMap)//1.0.0.7
    {
		log.info("Start");
    	String procName=null;
		ParameterDTO parameterDto = null;
		ParameterDTO parameterDto1 = null;
    	DAL dal=new DAL();
    	int parameterCount=0;
    	Map returnMap=new HashMap();
		ArrayList arrParameter=new ArrayList();
		Connection connection= null;
		
		if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		{
    	      procName="{call PKG_LOS_CUSTOMER_LIMIT.PR_SAVE_CAM_PARAMETERS(?,?,?,?,?, ?,?,? ,?)}";
    	      
    	      arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,customerLimitId));
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,creditDecisionDTO.getSaveCamString()));
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,entityId));
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,userId));
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR, "^"));
			  
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,"~"));
			  arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			  arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			  
			  arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.CLOB,commentAndRecommends));//1.0.0.7
			
		}
		
		try{
			connection=DBConnection.getConnection(dbConnectionMap);
			connection.setAutoCommit(false);
			dal.processSPROC(procName, arrParameter, dbConnectionMap,connection);
			parameterDto=(ParameterDTO)arrParameter.get(6);
			String status=parameterDto.getParameterValue().toString();//"S";//
			if((!status.equals("")) && status!=null)
			{
				if(status.equalsIgnoreCase("S"))
				{
				DBConnection.commitTransaction(connection);
				}
				else
				{
					DBConnection.rollbackTransaction(connection);
					log.error("processSPROC - FAIL:");
					log.error("processSPROC - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
				}
				returnMap.put("status", status);
			}
			parameterDto1=(ParameterDTO)arrParameter.get(7);
			String message="";
			if(parameterDto1!=null && parameterDto.getParameterValue()!=null)
				message=(String)parameterDto1.getParameterValue();
			returnMap.put("message", message);
			
			
			}
		catch (DBConnectionException dce) 
		{
			
			DBConnection.rollbackTransaction(connection);
			log.error("DBConnectionException - FAIL:");
			log.error("DBConnectionException - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("DBConnectionException - DBConnectionException - "+dce.getMessage());
		}
		catch (SQLException sqle) 
		{
			
			DBConnection.rollbackTransaction(connection);
			log.error("SQLException - FAIL:");
			log.error("SQLException - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("SQLException - "+sqle.getMessage());
		}
		catch (Exception e) 
		{
			
			DBConnection.rollbackTransaction(connection);
			log.error("Exception - FAIL:");
			log.error("Exception - Parameter : \r\n1. procName= " + procName + "; \r\n2. colParameter=( " + PrintParameterList.printParameterList(arrParameter) + " );");
			log.error("Exception - Exception - "+e.getMessage());
		}
		finally
		{
			DBConnection.closeConnection(connection);
		}
		
		log.info("End");
		return returnMap;
    }
	
	public CreditDecisionDTO getLeaseCAMInfo(String limitId, Map dbConnectionMap) throws DBConnectionException
	{	

		log.info("Start."); 
		
		CreditDecisionDTO creditDecisionDTO = null;
		ArrayList staticData = new ArrayList();
		Map map = new HashMap();
		DAL dal=new DAL();
    	int parameterCount=0;
		ArrayList arrParameter=new ArrayList();
		String procName=null;
		ParameterDTO parameterDto = null;
		  if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
		  {
			    procName="{call PKG_LOS_CUSTOMER_LIMIT.PR_GET_CAM_PARAMETERS(?, ?, ?, ? ,?)}";
			    
			    arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,limitId));//PN_CUSTOMER_LIMIT_ID
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));//PCUR_CAM_DETAILS
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));//PC_STATUS
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));//PC_MESSAGE
			 	
			 	arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CLOB,null));//1.0.0.7
			 	
		  }
		  
		    try 
		    {
				dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(1);
				ArrayList list = (ArrayList)parameterDto.getParameterValue();				
				if(list != null)
				{
					Iterator itr = list.iterator();
					Map resultSetMap = null;
					if(itr!=null)
					{
						while(itr.hasNext())
						{
							creditDecisionDTO = new CreditDecisionDTO();
							resultSetMap=(Map)itr.next();
							
							 if(resultSetMap.get("CL_CAM_DTL_ID")!=null)
							 {
								 creditDecisionDTO.setCam_camdtlID((String)resultSetMap.get("CL_CAM_DTL_ID").toString());
							 }
							 if(resultSetMap.get("CREDIT_RATING")!=null)
							 {
								 creditDecisionDTO.setCam_creditRating((String)resultSetMap.get("CREDIT_RATING").toString());
							 }
							 if(resultSetMap.get("PRODUCT_ID")!=null)
							 {
								 creditDecisionDTO.setCam_productId((String)resultSetMap.get("PRODUCT_ID").toString());
							 }
							 if(resultSetMap.get("ASSET_CATEGORY_ID")!=null)
							 {
								 creditDecisionDTO.setCam_AssetCatId((String)resultSetMap.get("ASSET_CATEGORY_ID").toString());
							 }
							 if(resultSetMap.get("TENOR")!=null)
							 {
								 creditDecisionDTO.setCam_maturityOfTrans((String)resultSetMap.get("TENOR").toString());
							 }
							 if(resultSetMap.get("CORPORATE_GUARANTEE")!=null)
							 {
								 creditDecisionDTO.setCam_coporateGuarantee((String)resultSetMap.get("CORPORATE_GUARANTEE").toString());
							 }
							 if(resultSetMap.get("COMFORT_LETTER_PARENT")!=null)
							 {
								 creditDecisionDTO.setCam_CLfromParent((String)resultSetMap.get("COMFORT_LETTER_PARENT").toString());
							 }
							 if(resultSetMap.get("MORTGAGE")!=null)
							 {
								 creditDecisionDTO.setCam_Mortgage((String)resultSetMap.get("MORTGAGE").toString());
							 }
							 if(resultSetMap.get("SECURITY_DEPOSIT")!=null)
							 {
								 creditDecisionDTO.setCam_securityDeposite((String)resultSetMap.get("SECURITY_DEPOSIT").toString());
							 }
							
							 if(resultSetMap.get("OTHERS")!=null)
							 {
								 creditDecisionDTO.setCam_others((String)resultSetMap.get("OTHERS").toString());
							 }
							 
							 /*if(resultSetMap.get("RECOMMENDATIONS")!=null)
							 {
								 creditDecisionDTO.setCam_recommandation((String)resultSetMap.get("RECOMMENDATIONS").toString());
							 }*/
							 
							 if(resultSetMap.get("RECOMMEND_SUBJECT_TO")!=null)
							 {
								 creditDecisionDTO.setCam_recommandationTo((String)resultSetMap.get("RECOMMEND_SUBJECT_TO").toString());
							 }
							 
						}
					}
				}
				// 1.0.0.7 start
				parameterDto = (ParameterDTO)arrParameter.get(4);
				String commentAndRecommends = (String)parameterDto.getParameterValue();
				if(commentAndRecommends != null)
				{
					 creditDecisionDTO.setCam_recommandation(commentAndRecommends);
				}
				// 1.0.0.7 end		
				
				
			} 
		    catch (DBConnectionException e) 
		    {
		    	log.error("DBConnectionException - "+e.getMessage());
			}
		//map.put("limitInfoData", staticData);
		log.info("End.");
		return creditDecisionDTO;
	
	}
/* ------------------------nishant end regarding lease cam cr 1.0.0.3 ----------------------------------------------------  */		
	//Added by vijay for CR Reject Review
	
		public Collection getCRRejectCases(String prospectId, Map dbConnectionMap)
		{
			log.info("Start");
			//log.debug("Parameter : \r\n                                                                            1. prospectId = "+prospectId+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
			DAL dal=new DAL();   	
			int parameterCount=0;
			ArrayList arrParameter=new ArrayList();		
			String procName=null;
			ArrayList list=null;
			ArrayList returnList=new ArrayList();
			CreditDecisionDTO crdDto=new CreditDecisionDTO();
			ParameterDTO parameterDto = null;
			if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
			{
				procName="{call PKG_LOS_TRN_CREDITDECISION.PR_GET_REJECT_RECORD(?,?,?,?)}";
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectId));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));
			}
			try
			{
				dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(1);
				list=(ArrayList)parameterDto.getParameterValue();
				parameterDto = (ParameterDTO)arrParameter.get(2);
				String status = "";
				if(parameterDto.getParameterValue()!=null)
				{
					status = parameterDto.getParameterValue().toString().trim() ;
				}
				parameterDto = (ParameterDTO)arrParameter.get(3);
				String message = "";
				if(parameterDto.getParameterValue()!=null)
				{
					message = parameterDto.getParameterValue().toString();
				}
				
				Iterator itr=list.iterator();
				if(itr!=null)
				{
					while(itr.hasNext())
					{
						Map map=(Map)itr.next();
						if(map.get("PROSPECT_NO")!=null)
						{
							crdDto.setProspectNo(map.get("PROSPECT_NO").toString());
						}
						if(map.get("REJECTED_BY")!=null)
						{
							crdDto.setRejectedBy(map.get("REJECTED_BY").toString());
						}
						if(map.get("REJECT_LEVEL")!=null)
						{
							crdDto.setRejectLevel(map.get("REJECT_LEVEL").toString());
						}
						if(map.get("REJECT_DATE")!=null)
						{
							crdDto.setRejectDate(map.get("REJECT_DATE").toString());
						}
						if(map.get("STATUS")!=null)
						{
							crdDto.setStatus(map.get("STATUS").toString());
						}
						if(map.get("REMARKS")!=null)
						{
							crdDto.setRemarks(map.get("REMARKS").toString());
						}
						returnList.add(crdDto);
					}
				}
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
			return returnList;
		}
		
		public Map saveCRReopen(String prospectCode, String userId, Map dbConnectionMap)
		{
			log.info("Start");
			//log.debug("Parameter : \r\n                                                                            1. prospectId = "+prospectCode+"; \r\n                                                                            2. dbConnectionMap = ("+PrintDBConnectionMap.printMap(dbConnectionMap)+"); \r\n");
			DAL dal=new DAL();   	
			int parameterCount=0;
			ArrayList arrParameter=new ArrayList();		
			String procName=null;
			ParameterDTO parameterDto = null;
			Map returnMap=new HashMap();
			if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
			{
				procName="{call PKG_LOS_TRN_CREDITDECISION.PR_REJECT_REVIEW_TRANSACTION(?,?,?,?)}";
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+prospectCode));//prospect code
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,""+userId));//User ID
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));//status
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.VARCHAR,null));//message
			}
			try
			{
				dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(2);
				String status = "";
				if(parameterDto.getParameterValue()!=null)
				{
					status = parameterDto.getParameterValue().toString().trim();
					returnMap.put("returnStatus", status);
				}
				parameterDto = (ParameterDTO)arrParameter.get(3);
				String message = "";
				if(parameterDto.getParameterValue()!=null)
				{
					message = parameterDto.getParameterValue().toString();
					returnMap.put("returnMsg", message);
				}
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
		
		public Collection getCrReopenHistory(CrofficerLavel crDto ,String entityId,Map dbConnectionMap)
		{
			log.info("Start" );
			DAL dal=new DAL();
			int parameterCount=0;
			ArrayList arrParameter=new ArrayList();
			String procName=null;
			CrofficerLavel crdto =null;
			Collection colCrReopen =null;
			ParameterDTO parameterDto = null;
			
			if(dbConnectionMap.get("DB_SERVER").toString().equals("ORACLE"))
			{
				procName="{call QC_LOS.PKG_LOS_TRN_CREDITDECISION.PR_GETREOPENOFFICERHIST(?,?)}";  // change  are required for oracle Demo 
				arrParameter.add(new ParameterDTO(++parameterCount,"IN",oracle.jdbc.OracleTypes.VARCHAR,crDto.getProspectId()));
				arrParameter.add(new ParameterDTO(++parameterCount,"OUT",oracle.jdbc.OracleTypes.CURSOR,null));
				
			}
				
			
			try
			{
				dal.processSPROC(procName, arrParameter, dbConnectionMap);
				parameterDto = (ParameterDTO)arrParameter.get(1);
				ArrayList list=(ArrayList)parameterDto.getParameterValue();
				Iterator itr=null;
				if(list!=null)
				{
					itr = list.iterator();
				}
				Map resultSetMap = null;
				if(itr!=null)
				{
					colCrReopen =new ArrayList();
					while(itr.hasNext())
					{
						crdto = new CrofficerLavel();
						resultSetMap=(Map)itr.next();
						crdto.setAction((String)resultSetMap.get("ACTION_BY_CROFFICER"));
						crdto.setActionDate((String)resultSetMap.get("APPROVALDATE"));
						crdto.setUser((String)resultSetMap.get("USER"));
						colCrReopen.add(crdto);
					}	
				}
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
			
			return colCrReopen;
		}
		//end of added by vijay for CR Reject Review
		
	
}
