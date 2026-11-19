/*HEADER INFO
+  File NAME 	: CreditDecisionDTO.java
+  PURPOSE		: 
+  CREATED BY	: 
+  CREATION DATE	: 
+  INITIAL VERSION : 1.0.0
+  **********************************************************************************************************************************
+  VERSION NO   UPDATED BY       UPDATED ON      	REASON FOR CHANGE
+  1.0.0.1	     Apurva   		 23-Jul-2018		 QA bugId-55560 other term and condition
+  1.0.0.2       Ahtesham        19-DEC-2022        KYC Comolaince
+  1.0.0.3       Hemant Kumar     07-FEb-2023        CR- implant dropdown added
+  1.0.0.4       Narottam Biswal  22-NOV-2023       CR - LEI Requirement
+  1.0.0.5       Narottam Biswal  01-Oct-2024       CR:- PO and LOI for equipment
+  1.0.0.6       Sanchi Agarwal   19-Nov-2026       CR - MLA Agreement Information fields added
+  **********************************************************************************************************************************
*/

package qc.los.dto;

public class CreditDecisionDTO 
{
	
	private String creditDecisionId;
	private String creditDecisionProspectId;
	private String creditDecisionLevelId;
	private String sanctionedAmount;
	private String creditDecisionValue;
	private String decisionDateTime;
	private String decisionBy;
	private String remark;
	private String creditRejectCode;
	private String createdBy;
	private String createdDateTime;
	private String updatedBy;
	private String updatedDateTime;
	private String status;
	private String flag;
	private String creditRejectName;
	private String creditDecisionStatus;
	private String creditDecisionStatusName;
	private String creditDecisionLevelName;
	private String branchId;
	private String npaStage;
	private String schemeId;
	
	private String createdByName;
	private String updateByName;
	private String obs_hiddata = "";
	private String sEmpType="";
	private String sProspectID="";
	private String sTotScore = "";
	private String sRemark = "";
	private String sRecommeded = "";
	private String sCrOfficer = "";
	private String sPlace = "";
	private String sDate = "";
	private String sTiming = "";
	
	
	private String sNameOfSecEmp="";
	private String sLoanAmt="";
	private String sTenor="";
	private String sChannelType="";
	private String sChannelName="";
	private String sAgentName="";
	private String sDateOfPD="";
	private String sEmpTypeCAM="";
	private String sEstmdPropCost="";
	private String sEstmdMrgnMoney="";
	private String sEstmdLtv="";
	private String sCreditBreau="";
	private String sCreditBreauCCL="";
	private String sGradingScore="";
	private String sResdFI="";
	private String sResdFICCL="";
	private String sIncGrossTTL="";
	private String sExpBuss="";
	private String sEmiBuss="";
	private String sIncNet="";
	private String sExpHL="";
	private String sEMIPersLoan="";
	private String sSurplusAssd="";
	private String sIncClbdFamily="";
	private String sSurplusTTL="";
	private String sContGency="";
	private String sIncDisbEMI="";
	private String sIIRCap="";
	private String sEmiElgbl="";
	private String sElegbleLoan="";
	private String sRoundOFF="";
	private String sSplTrmsCond="";
	/* Control Added By Ambar Gupta For CAM phase 2 MultiLavel Cr Decision  */
	private String sActionByCRO="";
	private String sCRRemark="";
	private String sRejectCode="";
	private String sSNo="";
	private String sDecisonDate = "";
	private String cibilScore="";
	private String remarks="";
	private String hdn_sanctionDetails="";
	private String entityId="";
	//added by vijay
	private String prospectNo;
	private String rejectLevel;
	private String rejectDate;
	private String rejectedBy;
	private String dm_financeAmount;
	private String dm_tenor;
	private String dm_creditPeriod;
	private String dm_paymentTodealer;
	private String dm_expectedDeliveryDate;
	private String dm_actualPODate;
	private String dm_branch;
	private String dm_relationshipManager;
	private String dm_mailPOTo;
	private String dm_mailPOCC;
	private String dm_termsAndCondition;
	
	private String otherCondition;// 1.0.0.1
	
	private String showPo;
	
	//added by nishant for Lease CAM CR start
	
		private String cam_camdtlID;
		private String cam_creditRating;
		private String cam_productName;
		private String cam_productId;
		private String cam_AssetCatName;
		private String cam_AssetCatId;
		private String cam_maturityOfTrans;
		private String cam_coporateGuarantee;
		private String cam_CLfromParent;
		private String cam_Mortgage;
		private String cam_securityDeposite;
		private String cam_others;
		private String cam_transactionType;
		private String cam_recommandation;
		private String cam_recommandationTo;
		private String saveCamString;
		private String assetCategoryId;
		
	//added by nishant for Lease CAM CR end
		//add start by sunny
		private String limitCode;
		private String approvedLimitAmount;
		private String availableLimitAmount;
		private String groupeCode;
		private String hid_limitId;
		private String limitEditFlag;
		//add end by sunny
		
		//Start by 1.0.0.2
		private String beneAuthExemptReason;
		private String beneAuthExemptflgTemp;
		private String beneAuthSignflag;
		
		//start by 1.0.0.4
		private String leiReason;
	     private String leiReasonFlag;
	     private String leiExistsFlag;
		//end by 1.0.0.4
		private String poLoiStr;//1.0.0.5
	     
	     
	     
		public String getPoLoiStr() {
			return poLoiStr;
		}

		public void setPoLoiStr(String poLoiStr) {
			this.poLoiStr = poLoiStr;
		}

		public String getBeneAuthSignflag() {
			return beneAuthSignflag;
		}
		
		public String getLeiExistsFlag() {
			return leiExistsFlag;
		}

		public void setLeiExistsFlag(String leiExistsFlag) {
			this.leiExistsFlag = leiExistsFlag;
		}

		public String getLeiReason() {
			return leiReason;
		}
		public void setLeiReason(String leiReason) {
			this.leiReason = leiReason;
		}
		public String getLeiReasonFlag() {
			return leiReasonFlag;
		}
		public void setLeiReasonFlag(String leiReasonFlag) {
			this.leiReasonFlag = leiReasonFlag;
		}
		public void setBeneAuthSignflag(String beneAuthSignflag) {
			this.beneAuthSignflag = beneAuthSignflag;
		}
		public String getBeneAuthExemptflgTemp() {
			return beneAuthExemptflgTemp;
		}
		public void setBeneAuthExemptflgTemp(String beneAuthExemptflgTemp) {
			this.beneAuthExemptflgTemp = beneAuthExemptflgTemp;
		}
		public String getBeneAuthExemptReason() {
			return beneAuthExemptReason;
		}
		public void setBeneAuthExemptReason(String beneAuthExemptReason) {
			this.beneAuthExemptReason = beneAuthExemptReason;
		}
		//End 1.0.0.2
		//add start sunny
		private String onlinePaymentType;
		private String sdAmtExemptFlg;
		private String sdExemptReason;
		private String sdAmtExemptFlgTemp;
		private String sdExistFlg;
		
		private String dm_implant;//1.0.0.3
		
		public String getDm_implant() {
			return dm_implant;
		}
		public void setDm_implant(String dm_implant) {
			this.dm_implant = dm_implant;
		}
		public String getSdExistFlg() {
			return sdExistFlg;
		}
		public void setSdExistFlg(String sdExistFlg) {
			this.sdExistFlg = sdExistFlg;
		}
		
		public String getSdAmtExemptFlgTemp() {
			return sdAmtExemptFlgTemp;
		}
		public void setSdAmtExemptFlgTemp(String sdAmtExemptFlgTemp) {
			this.sdAmtExemptFlgTemp = sdAmtExemptFlgTemp;
		}
		public String getSdAmtExemptFlg() {
			return sdAmtExemptFlg;
		}
		public void setSdAmtExemptFlg(String sdAmtExemptFlg) {
			this.sdAmtExemptFlg = sdAmtExemptFlg;
		}
		public String getSdExemptReason() {
			return sdExemptReason;
		}
		public void setSdExemptReason(String sdExemptReason) {
			this.sdExemptReason = sdExemptReason;
		}
		public String getOnlinePaymentType() {
			return onlinePaymentType;
		}
		public void setOnlinePaymentType(String onlinePaymentType) {
			this.onlinePaymentType = onlinePaymentType;
		}
		//add end sunny
		
		
		
		//add start by sunny
		public String getLimitEditFlag() {
			return limitEditFlag;
		}
		public void setLimitEditFlag(String limitEditFlag) {
			this.limitEditFlag = limitEditFlag;
		}
		public String getLimitCode() {
			return limitCode;
		}
		public String getHid_limitId() {
			return hid_limitId;
		}
		public void setHid_limitId(String hid_limitId) {
			this.hid_limitId = hid_limitId;
		}
		public void setLimitCode(String limitCode) {
			this.limitCode = limitCode;
		}
		public String getApprovedLimitAmount() {
			return approvedLimitAmount;
		}
		public void setApprovedLimitAmount(String approvedLimitAmount) {
			this.approvedLimitAmount = approvedLimitAmount;
		}
		public String getAvailableLimitAmount() {
			return availableLimitAmount;
		}
		public void setAvailableLimitAmount(String availableLimitAmount) {
			this.availableLimitAmount = availableLimitAmount;
		}
		public String getGroupeCode() {
			return groupeCode;
		}
		public void setGroupeCode(String groupeCode) {
			this.groupeCode = groupeCode;
		}
		//add end by sunny
		
		
public String getProspectNo() {
		return prospectNo;
	}
	public void setProspectNo(String prospectNo) {
		this.prospectNo = prospectNo;
	}
	public String getRejectLevel() {
		return rejectLevel;
	}
	public void setRejectLevel(String rejectLevel) {
		this.rejectLevel = rejectLevel;
	}
	public String getRejectDate() {
		return rejectDate;
	}
	public void setRejectDate(String rejectDate) {
		this.rejectDate = rejectDate;
	}
	public String getRejectedBy() {
		return rejectedBy;
	}
	public void setRejectedBy(String rejectedBy) {
		this.rejectedBy = rejectedBy;
	}
	
	//end of added by Vijay
	public String getCibilScore() {
		return cibilScore;
	}
	public void setCibilScore(String cibilScore) {
		this.cibilScore = cibilScore;
	}
	private String sHidRoi="";
	
	public String getsNameOfSecEmp() {
		return sNameOfSecEmp;
	}
	public String getsLoanAmt() {
		return sLoanAmt;
	}
	public String getsTenor() {
		return sTenor;
	}
	public String getsChannelType() {
		return sChannelType;
	}
	public String getsChannelName() {
		return sChannelName;
	}
	public String getsAgentName() {
		return sAgentName;
	}
	public String getsDateOfPD() {
		return sDateOfPD;
	}
	public String getsEmpTypeCAM() {
		return sEmpTypeCAM;
	}
	public String getsEstmdPropCost() {
		return sEstmdPropCost;
	}
	public String getsEstmdMrgnMoney() {
		return sEstmdMrgnMoney;
	}
	public String getsEstmdLtv() {
		return sEstmdLtv;
	}
	public String getsCreditBreau() {
		return sCreditBreau;
	}
	public String getsCreditBreauCCL() {
		return sCreditBreauCCL;
	}
	public String getsGradingScore() {
		return sGradingScore;
	}
	public String getsResdFI() {
		return sResdFI;
	}
	public String getsResdFICCL() {
		return sResdFICCL;
	}
	public String getsIncGrossTTL() {
		return sIncGrossTTL;
	}
	public String getsExpBuss() {
		return sExpBuss;
	}
	public String getsEmiBuss() {
		return sEmiBuss;
	}
	public String getsIncNet() {
		return sIncNet;
	}
	public String getsExpHL() {
		return sExpHL;
	}
	public String getsEMIPersLoan() {
		return sEMIPersLoan;
	}
	public String getsSurplusAssd() {
		return sSurplusAssd;
	}
	public String getsIncClbdFamily() {
		return sIncClbdFamily;
	}
	public String getsSurplusTTL() {
		return sSurplusTTL;
	}
	public String getsContGency() {
		return sContGency;
	}
	public String getsIncDisbEMI() {
		return sIncDisbEMI;
	}
	public String getsIIRCap() {
		return sIIRCap;
	}
	public String getsEmiElgbl() {
		return sEmiElgbl;
	}
	public String getsElegbleLoan() {
		return sElegbleLoan;
	}
	public String getsRoundOFF() {
		return sRoundOFF;
	}
	public String getsActionByCRO() {
		return sActionByCRO;
	}
	public String getsCRRemark() {
		return sCRRemark;
	}
	public void setsNameOfSecEmp(String nameOfSecEmp) {
		sNameOfSecEmp = nameOfSecEmp;
	}
	public void setsLoanAmt(String loanAmt) {
		sLoanAmt = loanAmt;
	}
	public void setsTenor(String tenor) {
		sTenor = tenor;
	}
	public void setsChannelType(String channelType) {
		sChannelType = channelType;
	}
	public void setsChannelName(String channelName) {
		sChannelName = channelName;
	}
	public void setsAgentName(String agentName) {
		sAgentName = agentName;
	}
	public void setsDateOfPD(String dateOfPD) {
		sDateOfPD = dateOfPD;
	}
	public void setsEmpTypeCAM(String empTypeCAM) {
		sEmpTypeCAM= empTypeCAM;
	}
	public void setsEstmdPropCost(String estmdPropCost) {
		sEstmdPropCost = estmdPropCost;
	}
	public void setsEstmdMrgnMoney(String estmdMrgnMoney) {
		sEstmdMrgnMoney = estmdMrgnMoney;
	}
	public void setsEstmdLtv(String estmdLtv) {
		sEstmdLtv = estmdLtv;
	}
	public void setsCreditBreau(String creditBreau) {
		sCreditBreau = creditBreau;
	}
	public void setsCreditBreauCCL(String creditBreauCCL) {
		sCreditBreauCCL = creditBreauCCL;
	}
	public void setsGradingScore(String gradingScore) {
		sGradingScore = gradingScore;
	}
	public void setsResdFI(String resdFI) {
		sResdFI = resdFI;
	}
	public void setsResdFICCL(String resdFICCL) {
		sResdFICCL = resdFICCL;
	}
	public void setsIncGrossTTL(String incGrossTTL) {
		sIncGrossTTL = incGrossTTL;
	}
	public void setsExpBuss(String expBuss) {
		sExpBuss = expBuss;
	}
	public void setsEmiBuss(String emiBuss) {
		sEmiBuss = emiBuss;
	}
	public void setsIncNet(String incNet) {
		sIncNet = incNet;
	}
	public void setsExpHL(String expHL) {
		sExpHL = expHL;
	}
	public void setsEMIPersLoan(String persLoan) {
		sEMIPersLoan = persLoan;
	}
	public void setsSurplusAssd(String surplusAssd) {
		sSurplusAssd = surplusAssd;
	}
	public void setsIncClbdFamily(String incClbdFamily) {
		sIncClbdFamily = incClbdFamily;
	}
	public void setsSurplusTTL(String surplusTTL) {
		sSurplusTTL = surplusTTL;
	}
	public void setsContGency(String contGency) {
		sContGency = contGency;
	}
	public void setsIncDisbEMI(String incDisbEMI) {
		sIncDisbEMI = incDisbEMI;
	}
	public void setsIIRCap(String cap) {
		sIIRCap = cap;
	}
	public void setsEmiElgbl(String emiElgbl) {
		sEmiElgbl = emiElgbl;
	}
	public void setsElegbleLoan(String elegbleLoan) {
		sElegbleLoan = elegbleLoan;
	}
	public void setsRoundOFF(String roundOFF) {
		sRoundOFF = roundOFF;
	}
	public void setsActionByCRO(String actionByCRO) {
		sActionByCRO = actionByCRO;
	}
	public void setsCRRemark(String remark) {
		sCRRemark = remark;
	}

	
	
	
	public String getCreatedByName() {
		return createdByName;
	}
	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}
	public String getCreditDecisionId() {
		return creditDecisionId;
	}
	public void setCreditDecisionId(String creditDecisionId) {
		this.creditDecisionId = creditDecisionId;
	}
	public String getCreditDecisionProspectId() {
		return creditDecisionProspectId;
	}
	public void setCreditDecisionProspectId(String creditDecisionProspectId) {
		this.creditDecisionProspectId = creditDecisionProspectId;
	}
	public String getCreditDecisionLevelId() {
		return creditDecisionLevelId;
	}
	public void setCreditDecisionLevelId(String creditDecisionLevelId) {
		this.creditDecisionLevelId = creditDecisionLevelId;
	}
	public String getSanctionedAmount() {
		return sanctionedAmount;
	}
	public void setSanctionedAmount(String sanctionedAmount) {
		this.sanctionedAmount = sanctionedAmount;
	}
	public String getCreditDecisionValue() {
		return creditDecisionValue;
	}
	public void setCreditDecisionValue(String creditDecisionValue) {
		this.creditDecisionValue = creditDecisionValue;
	}
	public String getDecisionDateTime() {
		return decisionDateTime;
	}
	public void setDecisionDateTime(String decisionDateTime) {
		this.decisionDateTime = decisionDateTime;
	}
	public String getDecisionBy() {
		return decisionBy;
	}
	public void setDecisionBy(String decisionBy) {
		this.decisionBy = decisionBy;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public String getCreditRejectCode() {
		return creditRejectCode;
	}
	public void setCreditRejectCode(String creditRejectCode) {
		this.creditRejectCode = creditRejectCode;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDateTime() {
		return createdDateTime;
	}
	public void setCreatedDateTime(String createdDateTime) {
		this.createdDateTime = createdDateTime;
	}
	public String getUpdatedBy() {
		return updatedBy;
	}
	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}
	public String getUpdatedDateTime() {
		return updatedDateTime;
	}
	public void setUpdatedDateTime(String updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public String getCreditRejectName() {
		return creditRejectName;
	}
	public void setCreditRejectName(String creditRejectName) {
		this.creditRejectName = creditRejectName;
	}
	public String getCreditDecisionStatus() {
		return creditDecisionStatus;
	}
	public void setCreditDecisionStatus(String creditDecisionStatus) {
		this.creditDecisionStatus = creditDecisionStatus;
	}
	public String getCreditDecisionStatusName() {
		return creditDecisionStatusName;
	}
	public void setCreditDecisionStatusName(String creditDecisionStatusName) {
		this.creditDecisionStatusName = creditDecisionStatusName;
	}
	public String getCreditDecisionLevelName() {
		return creditDecisionLevelName;
	}
	public void setCreditDecisionLevelName(String creditDecisionLevelName) {
		this.creditDecisionLevelName = creditDecisionLevelName;
	}
	public String getUpdateByName() {
		return updateByName;
	}
	public void setUpdateByName(String updateByName) {
		this.updateByName = updateByName;
	}
	
	  public String getAllProperty()
	    {
	    	String allPropertyNameAndvalue="";
	    	
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditDecisionId=  "+this.creditDecisionId+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditDecisionProspectId=  "+this.creditDecisionProspectId+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditDecisionLevelId=  "+this.creditDecisionLevelId+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sanctionedAmount=  "+this.sanctionedAmount+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditDecisionValue=  "+this.creditDecisionValue+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                decisionDateTime=  "+this.decisionDateTime+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                decisionBy=  "+this.decisionBy+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                remark=  "+this.remark+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditRejectCode=  "+this.creditRejectCode+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                createdBy=  "+this.createdBy+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                createdDateTime=  "+this.createdDateTime+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                updatedBy=  "+this.updatedBy+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                updatedDateTime=  "+this.updatedDateTime+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                status=  "+this.status+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                flag=  "+this.flag+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditRejectName=  "+this.creditRejectName+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditDecisionStatus=  "+this.creditDecisionStatus+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditDecisionStatusName=  "+this.creditDecisionStatusName+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                creditDecisionLevelName=  "+this.creditDecisionLevelName+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                createdByName=  "+this.createdByName+"\r\n";
	    	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                updateByName=  "+this.updateByName+"";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                obs_hiddata=  "+this.obs_hiddata+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sEmpType=  "+this.sEmpType+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sProspectID=  "+this.sProspectID+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sTotScore=  "+this.sTotScore+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sRemark=  "+this.sRemark+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sRecommeded=  "+this.sRecommeded+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sCrOfficer=  "+this.sCrOfficer+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sPlace=  "+this.sPlace+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sDate=  "+this.sDate+"\r\n";
	       	allPropertyNameAndvalue=allPropertyNameAndvalue+"                                                                                sTiming=  "+this.sTiming+"\r\n";

	    	
	    	return allPropertyNameAndvalue;
	    }
	public String getBranchId() {
		return branchId;
	}
	public void setBranchId(String branchId) {
		this.branchId = branchId;
	}
	public String getNpaStage() {
		return npaStage;
	}
	public void setNpaStage(String npaStage) {
		this.npaStage = npaStage;
	}
	public String getSchemeId() {
		return schemeId;
	}
	public void setSchemeId(String schemeId) {
		this.schemeId = schemeId;
	}	
	public String getObs_hiddata() {
		return obs_hiddata;
	}
	public void setObs_hiddata(String obs_hiddata) {
		this.obs_hiddata = obs_hiddata;
	}
	public String getsEmpType() {
		return sEmpType;
	}
	public void setsEmpType(String empType) {
		sEmpType = empType;
	}
	public String getsProspectID() {
		return sProspectID;
	}
	public void setsProspectID(String prospectID) {
		sProspectID = prospectID;
	}
	public String getsTotScore() {
		return sTotScore;
	}
	public void setsTotScore(String totScore) {
		sTotScore = totScore;
	}
	public String getsRemark() {
		return sRemark;
	}
	public void setsRemark(String remark) {
		sRemark = remark;
	}
	public String getsRecommeded() {
		return sRecommeded;
	}
	public void setsRecommeded(String recommeded) {
		sRecommeded = recommeded;
	}
	public String getsCrOfficer() {
		return sCrOfficer;
	}
	public void setsCrOfficer(String crOfficer) {
		sCrOfficer = crOfficer;
	}
	public String getsPlace() {
		return sPlace;
	}
	public void setsPlace(String place) {
		sPlace = place;
	}
	public String getsDate() {
		return sDate;
	}
	public void setsDate(String date) {
		sDate = date;
	}
	public String getsTiming() {
		return sTiming;
	}
	public void setsTiming(String timing) {
		sTiming = timing;
	}
	public String getsHidRoi() {
		return sHidRoi;
	}
	public void setsHidRoi(String hidRoi) {
		sHidRoi = hidRoi;
	}
	public String getsRejectCode() {
		return sRejectCode;
	}
	public String getsSNo() {
		return sSNo;
	}
	public void setsRejectCode(String rejectCode) {
		sRejectCode = rejectCode;
	}
	public void setsSNo(String no) {
		sSNo = no;
	}
	public String getsDecisonDate() {
		return sDecisonDate;
	}
	public void setsDecisonDate(String decisonDate) {
		sDecisonDate = decisonDate;
	}
	public String getsSplTrmsCond() {
		return sSplTrmsCond;
	}
	public void setsSplTrmsCond(String splTrmsCond) {
		sSplTrmsCond = splTrmsCond;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getHdn_sanctionDetails() {
		return hdn_sanctionDetails;
	}
	public void setHdn_sanctionDetails(String hdn_sanctionDetails) {
		this.hdn_sanctionDetails = hdn_sanctionDetails;
	}
	public String getEntityId() {
		return entityId;
	}
	public void setEntityId(String entityId) {
		this.entityId = entityId;
	}
	public String getDm_financeAmount() {
		return dm_financeAmount;
	}
	public void setDm_financeAmount(String dm_financeAmount) {
		this.dm_financeAmount = dm_financeAmount;
	}
	public String getDm_tenor() {
		return dm_tenor;
	}
	public void setDm_tenor(String dm_tenor) {
		this.dm_tenor = dm_tenor;
	}
	public String getDm_creditPeriod() {
		return dm_creditPeriod;
	}
	public void setDm_creditPeriod(String dm_creditPeriod) {
		this.dm_creditPeriod = dm_creditPeriod;
	}
	public String getDm_paymentTodealer() {
		return dm_paymentTodealer;
	}
	public void setDm_paymentTodealer(String dm_paymentTodealer) {
		this.dm_paymentTodealer = dm_paymentTodealer;
	}
	public String getDm_expectedDeliveryDate() {
		return dm_expectedDeliveryDate;
	}
	public void setDm_expectedDeliveryDate(String dm_expectedDeliveryDate) {
		this.dm_expectedDeliveryDate = dm_expectedDeliveryDate;
	}
	public String getDm_actualPODate() {
		return dm_actualPODate;
	}
	public void setDm_actualPODate(String dm_actualPODate) {
		this.dm_actualPODate = dm_actualPODate;
	}
	public String getDm_branch() {
		return dm_branch;
	}
	public void setDm_branch(String dm_branch) {
		this.dm_branch = dm_branch;
	}
	public String getDm_relationshipManager() {
		return dm_relationshipManager;
	}
	public void setDm_relationshipManager(String dm_relationshipManager) {
		this.dm_relationshipManager = dm_relationshipManager;
	}
	public String getDm_mailPOTo() {
		return dm_mailPOTo;
	}
	public void setDm_mailPOTo(String dm_mailPOTo) {
		this.dm_mailPOTo = dm_mailPOTo;
	}
	public String getDm_mailPOCC() {
		return dm_mailPOCC;
	}
	public void setDm_mailPOCC(String dm_mailPOCC) {
		this.dm_mailPOCC = dm_mailPOCC;
	}
	public String getDm_termsAndCondition() {
		return dm_termsAndCondition;
	}
	public void setDm_termsAndCondition(String dm_termsAndCondition) {
		this.dm_termsAndCondition = dm_termsAndCondition;
	}
	public String getShowPo() {
		return showPo;
	}
	public void setShowPo(String showPo) {
		this.showPo = showPo;
	}
	public String getCam_creditRating() {
		return cam_creditRating;
	}
	public void setCam_creditRating(String cam_creditRating) {
		this.cam_creditRating = cam_creditRating;
	}
	public String getCam_productName() {
		return cam_productName;
	}
	public void setCam_productName(String cam_productName) {
		this.cam_productName = cam_productName;
	}
	public String getCam_productId() {
		return cam_productId;
	}
	public void setCam_productId(String cam_productId) {
		this.cam_productId = cam_productId;
	}
	public String getCam_AssetCatName() {
		return cam_AssetCatName;
	}
	public void setCam_AssetCatName(String cam_AssetCatName) {
		this.cam_AssetCatName = cam_AssetCatName;
	}
	public String getCam_AssetCatId() {
		return cam_AssetCatId;
	}
	public void setCam_AssetCatId(String cam_AssetCatId) {
		this.cam_AssetCatId = cam_AssetCatId;
	}
	public String getCam_maturityOfTrans() {
		return cam_maturityOfTrans;
	}
	public void setCam_maturityOfTrans(String cam_maturityOfTrans) {
		this.cam_maturityOfTrans = cam_maturityOfTrans;
	}
	public String getCam_coporateGuarantee() {
		return cam_coporateGuarantee;
	}
	public void setCam_coporateGuarantee(String cam_coporateGuarantee) {
		this.cam_coporateGuarantee = cam_coporateGuarantee;
	}
	public String getCam_CLfromParent() {
		return cam_CLfromParent;
	}
	public void setCam_CLfromParent(String cam_CLfromParent) {
		this.cam_CLfromParent = cam_CLfromParent;
	}
	public String getCam_Mortgage() {
		return cam_Mortgage;
	}
	public void setCam_Mortgage(String cam_Mortgage) {
		this.cam_Mortgage = cam_Mortgage;
	}
	public String getCam_securityDeposite() {
		return cam_securityDeposite;
	}
	public void setCam_securityDeposite(String cam_securityDeposite) {
		this.cam_securityDeposite = cam_securityDeposite;
	}
	public String getCam_others() {
		return cam_others;
	}
	public void setCam_others(String cam_others) {
		this.cam_others = cam_others;
	}
	public String getSaveCamString() {
		return saveCamString;
	}
	public void setSaveCamString(String saveCamString) {
		this.saveCamString = saveCamString;
	}
	public String getCam_camdtlID() {
		return cam_camdtlID;
	}
	public void setCam_camdtlID(String cam_camdtlID) {
		this.cam_camdtlID = cam_camdtlID;
	}
	public String getCam_recommandation() {
		return cam_recommandation;
	}
	public void setCam_recommandation(String cam_recommandation) {
		this.cam_recommandation = cam_recommandation;
	}
	public String getCam_transactionType() {
		return cam_transactionType;
	}
	public void setCam_transactionType(String cam_transactionType) {
		this.cam_transactionType = cam_transactionType;
	}
	public String getCam_recommandationTo() {
		return cam_recommandationTo;
	}
	public void setCam_recommandationTo(String cam_recommandationTo) {
		this.cam_recommandationTo = cam_recommandationTo;
	}
	public String getAssetCategoryId() {
		return assetCategoryId;
	}
	public void setAssetCategoryId(String assetCategoryId) {
		this.assetCategoryId = assetCategoryId;
	}
	public String getOtherCondition() {
		return otherCondition;
	}
	public void setOtherCondition(String otherCondition) {
		this.otherCondition = otherCondition;
	}
	
	//start 1.0.0.6
	private String mlaNumber;
	private String mlaDate;
	private String fixedProRataAmount;
	private String interimRentAmount;
	private String mlaSpecialConditions;
	private String authorizedPersonLessee;
	private String authorizedPersonLessor;
	private String mlaAgreementId;

	public String getMlaNumber() { return mlaNumber; }
	public void setMlaNumber(String mlaNumber) { this.mlaNumber = mlaNumber; }
	public String getMlaDate() { return mlaDate; }
	public void setMlaDate(String mlaDate) { this.mlaDate = mlaDate; }
	public String getFixedProRataAmount() { return fixedProRataAmount; }
	public void setFixedProRataAmount(String fixedProRataAmount) { this.fixedProRataAmount = fixedProRataAmount; }
	public String getInterimRentAmount() { return interimRentAmount; }
	public void setInterimRentAmount(String interimRentAmount) { this.interimRentAmount = interimRentAmount; }
	public String getMlaSpecialConditions() { return mlaSpecialConditions; }
	public void setMlaSpecialConditions(String mlaSpecialConditions) { this.mlaSpecialConditions = mlaSpecialConditions; }
	public String getAuthorizedPersonLessee() { return authorizedPersonLessee; }
	public void setAuthorizedPersonLessee(String authorizedPersonLessee) { this.authorizedPersonLessee = authorizedPersonLessee; }
	public String getAuthorizedPersonLessor() { return authorizedPersonLessor; }
	public void setAuthorizedPersonLessor(String authorizedPersonLessor) { this.authorizedPersonLessor = authorizedPersonLessor; }
	public String getMlaAgreementId() { return mlaAgreementId; }
	public void setMlaAgreementId(String mlaAgreementId) { this.mlaAgreementId = mlaAgreementId; }
	//end 1.0.0.6

}
