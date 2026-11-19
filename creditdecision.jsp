<!--
 #  HEADER INFO
#  File NAME 	: creditDecision.jsp
#  PURPOSE		: 
#  INITIAL VERSION : 1.0.0.0
#  **********************************************************************************************************************************
#  VERSION NO   UPDATED BY       UPDATED ON      REASON FOR CHANGE
#  1.0.0.0.1	 Ravi			 21-Apr-2016	 bug 32352
#  1.0.0.2	     Ravi   		 20-Jul-2016	 CR:- Add customer service
#  1.0.0.2.1	 Ravi   		 23-Aug-2016	 bug:-35156.
#  1.0.0.3.0	 Ravi   		 24-Aug-2016	 bug:-production bug to change date on change the approval.
#  1.0.0.3.1	 Vibhash   		 21-Sep-2016	 Screen title Added and Refresh button Added
#  1.0.0.0.0	 Apurva			 11th jan 2018	 for btnSanctionId issue in customer limit
#  1.0.0.0.1	 Apurva			 11th jan 2018	 for entityname changes
#  1.0.0.0.2	 Apurva			 08 feb 2018	 for po report and alignment of po, cam, saction letter,credit history 
#  1.0.0.0.3	 Apurva			 09th mar 2018	 for email button 
#  1.0.0.0.4	 Apurva		 	 21 may 2018	 lease UAT bug
   1.0.0.0.5 	 Nishant		 6-JUN-2018	 	 header change for report
   1.0.0.0.6	 Nishant		 13-Jul-2018	 Lease CAM CR	
   1.0.0.0.7	 Nishant		 16-Jul-2018	 UAT bug Id: 59542 name change
   1.0.0.0.8	 Nishant		 16-Jul-2018	 commentted by nishant as no clarity on this.
#  1.0.0.9      Apurva Shukla    23-july-2018    QA bug-Id-55560 regarding other term and condition
#  1.0.0.10     Apurva Shukla    27-August-2018  UAT bug id-62416 regarding initiation changes
#  1.0.0.11     Ravi Kumar       17-Sep-2018     UAT bug changes level name as entity id
   1.0.0.12		Nishant Bansal	 12-Nov-2018	 UAT bug: 64476	rename approval level 1 for dm only.
   1.0.0.13		Apurva shukla    20-Nov-2018	 making lable changes on approval level in case of DM only
   1.0.0.14		Apurva shukla    15-feb-2019	 Changes made for CAM CR
   1.0.0.15		Nishant Bansal	 21-Feb-2019	 Added pencil for the textarea.
   1.0.0.16		Apurva shukla  	 10-MAY-2019	 LEASE CAM CR
   1.0.0.17		Ravinder kaur  	 09-Sep-2019	 PO Report and Email button is disabled when asset category is Equipment.
#  1.0.0.18	    Ravinder Kaur	 18-Feb-2020	 Asset Restructuring CR: Changes for DM View Mode.
   1.0.0.19		Ravi         	 06-Mar-2020	 PO buton disabled for transfer without changes cases.
   1.0.0.20		Sunny Pathak	 10-Sep-2020	 Limit Details section to be added on dm sanction screen.
   1.0.0.21		Sunny Pathak	 04-Nov-2020	 Changes for Workflow bugs resolution.
   1.0.0.22		Sunny Pathak	 28-Jan-2021	 CR - Paynimo Integration.
   1.0.0.23		Sunny Pathak	 19-Mar-2021	 Added a new condition for disable flag of initiate button.
   1.0.0.24		Hemant Kumar		19-Aug-2021		added new condition to disable Save, Save&Exit link for dm quotation
   1.0.0.25		swardi jagannath	29-sep-2021		add new dropdown for vendor to generate po  
   1.0.0.26		Priyanka Soni		13-Jun-2022		CR - Two buttons will be available for PO report on DM sanction PO report - Goods and PO report - Service
   1.0.0.27		Priyanka Soni		03-Aug-2022		CR - PO report - Service button should be hide
   1.0.0.28     Viplou Dhali     	23-SEP-2022	 	Show "View QDE configuration" Btn on crediet decision of customer & customer limit
   1.0.0.29     Ahtesham Husain  19-DEC-2022     KYC Complaince CR
   1.0.0.30     Hemant Kumar	  07-FEB-2023     CR Implant dropdown added
   1.0.0.31     Narottam Biswal   09-NOV-2023     CR - LEI Requirement
   1.0.0.32     Ahtesham Husain   30-Sep-2024    Vendor-po-and-loi-changes
   1.0.0.33     Narottam Biswal   01-Oct-2024    CR:- PO and LOI for equipment
   1.0.0.34     Ahtesham Husain   11-Nov-2024    PO and LOI for equipment button issue
   1.0.0.35     Ahtesham husain   11-Dec-2024    Generate PO button is disable for Passanger Car
   1.0.0.36     Nikhil Gupta	  08-Sep-2026     Bug 166936 - Duplicate entry found again in the Transaction Report_DMFL02000143945 is appearing twice - Case Ref: INC-116788
   1.0.0.37     Sanchi Agarwal   19-Nov-2026     CR - MLA Agreement Information section added on DM Sanction screen
 **********************************************************************************************************************************
 -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"    pageEncoding="ISO-8859-1" isELIgnored="false" %>

<%@page import="qc.sso.dto.*"%>
<%@page import="qc.los.dto.CreditDecisionDTO"%>
<%@ include file="../include/includeTld.inc"%>
<%
//commented bcos not using
	//String path = request.getContextPath();
	//String basePath = request.getScheme() + "://"+ request.getServerName() + ":" + request.getServerPort()+ path + "/";
%>

<!DOCTYPE HTML>
<html:html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge" />
<title>miFIN</title>
<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Expires" CONTENT="0">
<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link href="css/newlos.css" rel="stylesheet" type="text/css">
<link href="css/bootstrap.css" rel="stylesheet" type="text/css">
<link href="css/font-awesome.css" rel="stylesheet">
<link href="css/responsive.css" rel="stylesheet">
<style>
	textarea{
		    width: 96% !important;
	}
</style>


<script type="text/javascript" src="js/CalendarPopup.js"></script>
<script type="text/javascript" src="js/PopupWindow.js"></script>
<script type="text/javascript" src="js/date.js"></script>
<script type="text/javascript" src="js/AnchorPosition.js"></script>
<script src="js/angular.min.js"></script>
<script type="text/javascript" src="js/checkSessionAvailability.js"></script>
<script type="text/javascript" src="js/creditDecision.js"></script>
<script type="text/javascript" src="js/dateValidation.js"></script>
<script type="text/javascript" src="js/jquery.js"></script>
<script type="text/javascript" src="js/json2.js"></script>
<script type="text/javascript" src="js/validation.js"></script>
<script type="text/javascript" src="js/genericValidationlos.js"></script>

<script type="text/javascript">document.write(getCalendarStyles());</script>
<script type="text/javascript" ID="js19">
	var cal19 = new CalendarPopup();
	cal19.showYearNavigation();
	cal19.showYearNavigationInput();
	var row;
	var len=1;
	var idCount=1;
	var rowsLeft = 0;
	var hiddenRemovedIds = "";
	var hiddenPresentIds = "";
	var deletedId="";
	var delId="";
	var remarks="";
	<% int rows=1; %>
	var limitApp="";
	var entityName="";
	var responseFlag="Y";
	var firstLevel = false;//1.0.0.21
	var limitChanged = false;//1.0.0.21
	//1.0.0.17 start
	var loc_staticInfo="";
	<logic:notEmpty name="staticInfoDtl">
	loc_staticInfo='${staticInfoDtl}';
	</logic:notEmpty>
	//1.0.0.17 end
	
	// 1.0.0.37 start - MLA section asset category config
	// Comma-separated list of asset category IDs configured in losConstants.properties (key: los.creditDecision.mlaSection.assetCategoryIds)
	var mlaSectionAssetCatStr = '<bean:message bundle="losConstants" key="los.creditDecision.mlaSection.assetCategoryIds"/>';
	var mlaSectionAssetCatArr = mlaSectionAssetCatStr.split(",");
	// MLA Date editability config (losConstants.properties key: los.creditDecision.mlaDate.editable) Y=editable, N=disabled
	var mlaDateEditable = '<bean:message bundle="losConstants" key="los.creditDecision.mlaDate.editable"/>';
	// 1.0.0.37 end
	
	//start 1.0.0.33
	var vendorLoiPoDtlList="";
	<logic:notEmpty name="PCUR_VENDOR_PO_DTLS">
	 vendorLoiPoDtlList = ${PCUR_VENDOR_PO_DTLS};
	 </logic:notEmpty>
	 
	 <logic:notEmpty name="PCUR_VENDOR_PO_DTLS">

     // Check each object in the list where IS_ASSET_VENDOR=N and set GEN_COVERING_LETTER_LOI=N
     for (var i = 0; i < vendorLoiPoDtlList.length; i++) {
        if (vendorLoiPoDtlList[i].IS_ASSET_VENDOR === 'N') {
           // Set GEN_COVERING_LETTER_LOI to 'N'
           vendorLoiPoDtlList[i].GEN_COVERING_LETTER_LOI = 'N';
        }
     }
  </logic:notEmpty>
	 
	 var userTypeTemp="";
	 <logic:notEmpty name="userType" >
	 userTypeTemp = "<%= request.getAttribute("userType") %>";
	 </logic:notEmpty>
	 
	 
	 
	//end 1.0.0.33
	
</script>

<%@include file="../common/screenFieldsXRules.jsp"%>
<%@include file="../common/screenFieldsXValidation.jsp"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName();
if(!"80".equals(""+request.getServerPort()))
	basePath =basePath+":"+request.getServerPort();
basePath =basePath+path+"/";
%>
<%! String sTempData[][];
    String  strDdrcode[];
    String  strDdrValue[];
    String remarks = "" ;
    String lineStatus = "";
    String DropDownSavedValue = "";
    String RejectCodeSavedValue = "";
    String  Rejectcode[];
    String  RejectVal[];
    String SNO = "" ;
    String DecisonDate = "";
    String DropDownSavedCode="";
    String lineLabel="";//1.0.0.13
  %>
<script type="text/javascript">

		 var AgencyTypeArr = new Array();
		 var AgencyNameArr = new Array();
		 var AgentArr = new Array();
		 var SdPaymentArr = new Array();//1.0.0.22
		 
		 <%int i =0;%>
		 //1.0.0.22 start
		 <logic:notEmpty name ="sdPaymentCol">
		 var sdPaymentCol = '<%= request.getAttribute("sdPaymentCol")%>'; 
		 sdPaymentCol = JSON.parse(sdPaymentCol);
		 for(var j = 0;j<sdPaymentCol.ONLINE_PAYMENT_TYPE_MASTER.length;j++){
			 SdPaymentArr[j]=new Array(3);
			 SdPaymentArr[j][0]=sdPaymentCol.ONLINE_PAYMENT_TYPE_MASTER[j].ID;
			 SdPaymentArr[j][1]=sdPaymentCol.ONLINE_PAYMENT_TYPE_MASTER[j].NAME;
			 SdPaymentArr[j][2]=sdPaymentCol.ONLINE_PAYMENT_TYPE_MASTER[j].ENABLE_PRE_SANC_PYMNT_LINK;
		 }
		 </logic:notEmpty>
		 //1.0.0.22 end
		 
				 
    <logic:notEmpty name ="colSourceTypeMaster">
   	<logic:iterate id="itrAgencyType" name="colSourceTypeMaster">
    	AgencyTypeArr[<%=i%>]=new Array(3);
    	AgencyTypeArr[<%=i%>][0]="<bean:write name="itrAgencyType" property="masterId"/>";
		AgencyTypeArr[<%=i%>][1]="<bean:write name="itrAgencyType" property="masterCode"/>";
    	AgencyTypeArr[<%=i++%>][2]="<bean:write name="itrAgencyType" property="masterName" filter="false" />";
    </logic:iterate>
    </logic:notEmpty>
     <%i =0;%>
    <logic:notEmpty name ="colSourceNameMaster">
    <logic:iterate id="itrAgencyName" name="colSourceNameMaster" indexId="idxAgencyName">
    	AgencyNameArr[<%=i%>]=new Array(4);
    	AgencyNameArr[<%=i%>][0]="<bean:write name="itrAgencyName" property="masterId"/>";
		AgencyNameArr[<%=i%>][1]="<bean:write name="itrAgencyName" property="masterCode"/>";
    	AgencyNameArr[<%=i%>][2]="<bean:write name="itrAgencyName" property="masterName"/>";
    	AgencyNameArr[<%=i++%>][3]="<bean:write name="itrAgencyName" property="masterParentId" filter="false" />";
    </logic:iterate>
    </logic:notEmpty>
    
    <%i =0;%>
    <logic:notEmpty name ="colSourceAgentMaster">
    <logic:iterate id="itrAgent" name="colSourceAgentMaster" indexId="idxAgent">
    	AgentArr[<%=i%>]=new Array(4);
    	AgentArr[<%=i%>][0]="<bean:write name="itrAgent" property="masterId"/>";
		AgentArr[<%=i%>][1]="<bean:write name="itrAgent" property="masterCode"/>";
    	AgentArr[<%=i%>][2]="<bean:write name="itrAgent" property="masterName"/>";
    	AgentArr[<%=i++%>][3]="<bean:write name="itrAgent" property="masterParentId" filter="false" />";
    </logic:iterate>
    </logic:notEmpty>
    var productId = <%= request.getAttribute("productId")%>;
    var bracnhId = '<bean:write name="losSessionInformationDTO" property="branch"/>';
    
    
		function dis()
		{
		
		  document.forms[0].Date.value="<bean:write name ="llmSessionUserInformationDTO" property="businessDate"/>";  //1.0.0.3.0 ravi  production bug
		  <% if(("Y").equals((String)request.getAttribute("CamFlag")))
       			{%>
		  var ddCRO = document.getElementById("actionbycrofficer");
		  var ddRJT = document.getElementById("rejectcode");
		 // alert(document.getElementById('actionbycrofficer').options[document.getElementById('actionbycrofficer').selectedIndex].value);
		if(ddCRO.options[ddCRO.selectedIndex].value == "1000000002")
		 {
		    
		    ddRJT.disabled = false;
		 }
		else
		 {
			
		    ddRJT.selectedIndex = 0;
		    ddRJT.disabled = true;    
		 }
		<%
		}
		%>
		}
		
		function changeStatus()
		{
			var bool = confirm(("Do you want to change the status?").toUpperCase());
			if(bool)
			{
				if(document.forms[0].screenID.selectedIndex == 0)
				{
					alert(("Please select a stage to go back to.").toUpperCase());
					return;
				}
				var screenId = document.forms[0].screenID.value;
				document.forms[0].action = "goToProspectChangeStatusAction.do?status="+screenId;
				document.forms[0].method = "post";
				//alert("document.forms[0].Action : "+document.forms[0].Action);
				document.forms[0].submit();
			}
			else
			{
				return;
			}
		}
		
			//Mayank agrawal for  report maker screen 29-09-2014
			function showMakerReport(){
			var t= '<bean:write name="losSessionInformationDTO" property="prospectNo"/>';
			 var url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId=1000001657&actionId=1000001657&prospectCode="+t+"&viewHeaderFlag=Y"; //1.0.0.0.5          
		
			  var self=window.open(url,"Reports","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
			}
		function saveCrlavel()
		{
			   <% if(("Y").equals((String)request.getAttribute("CamFlag")))
       			{%> 
       		           // if(document.getElementById('lineStatus').value == "E")
       		         if(document.getElementById('lineStatus') != null)
		             {
						  var a = document.getElementById('remark');
						  var b = document.getElementById('sn').value;
						  var c = document.getElementById('Date').value;
						 					  
						  document.forms[0].sActionByCRO.value = document.getElementById('actionbycrofficer').options[document.getElementById('actionbycrofficer').selectedIndex].value;
						  document.forms[0].sCRRemark.value    = a.value;
						  document.forms[0].sRejectCode.value  = document.getElementById('rejectcode').options[document.getElementById('rejectcode').selectedIndex].value;
						  document.forms[0].sSNo12.value       = b; 
						  document.forms[0].sDecisonDate.value = c;
						return true;
					  }
					  else
					  {
					    alert(("You are not Authorized to perform this activity or Author and Maker will be same Please Check. ").toUpperCase());
					    return false;
					  }
				 <%
				 }
				 %> 
			
		}
		//1.0.0.28 Start
		function getConfigurationDetails()
		{
			  
			  var paramList=document.getElementById("partnerId").value+"^"+document.getElementById("partnerSchemeId").value+"^"+document.getElementById("qdeAppId").value;
			  var url =   "dynamicWindow.do?actionPerformed=dynamicWindow&windowId=1000000005&paramList="+paramList+"";
			  var self=window.open(url,"dynamicWindow","width=800px,height=500px,left=400px,titlebar=yes,scrollbars=yes,toolbar=no,maximize=no,menubar=no,minimize=no,statusbar=no");
			
		}
		//1.0.0.28 End
		//Start 1.0.0.32
		function disabledGenLoi(obj)
		{
			  var vendorId=obj.value;
			  var btnLoi = document.getElementById("btnLOI");  // Cache button reference
			  var btnPO = document.getElementById("btnPO");  //1.0.0.34
			  
			  <logic:notEmpty name="PCUR_VENDOR_PO_DTLS">
			if(loc_staticInfo!=null && loc_staticInfo!="" && "1000000003"==JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ASSET_CATEGORY_ID) //Add by 1.0.0.35
             {
              if (btnLoi) {
                 var enabled = false;  // Flag to track whether the button should be enabled
        
                   for (var i = 0; i < vendorLoiPoDtlList.length; i++) {
                        if (vendorLoiPoDtlList[i].IS_ASSET_VENDOR === 'Y' && vendorLoiPoDtlList[i].VENDOR_ID === vendorId && vendorLoiPoDtlList[i].GEN_COVERING_LETTER_LOI === 'Y') {//1.0.0.34
                                  enabled = true;
                                   break;  // Stop looping once a match is found
                          }
                        }
        
                           btnLoi.disabled = !enabled;  // Enable/disable button based on the flag
                  }
             }
			   </logic:notEmpty>
				//1.0.0.34
			   <logic:notEmpty name="PCUR_VENDOR_PO_DTLS">
			   if(loc_staticInfo!=null && loc_staticInfo!="" && "1000000003"==JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ASSET_CATEGORY_ID) //Add by 1.0.0.35
               {
	              if (btnPO) {
	                 var enabledPO = false;  // Flag to track whether the button should be enabled
	        
	                   for (var i = 0; i < vendorLoiPoDtlList.length; i++) {
	                        if (vendorLoiPoDtlList[i].VENDOR_ID === vendorId && vendorLoiPoDtlList[i].GEN_COVERING_LETTER_PO === 'Y') {
	                        	enabledPO = true;
	                                   break;  // Stop looping once a match is found
	                          }
	                        }
	        
	                   btnPO.disabled = !enabledPO;  // Enable/disable button based on the flag
	                  }
               }  
			 </logic:notEmpty>
				   //1.0.0.34
		}
		//End 1.0.0.32
</script>
<jsp:include page="creditDecisionInc.jsp" />
<!-- added by sunny -->
<script type="text/javascript">
			

			
			var app = angular.module('losCreditDecisionApp', []);	
			
			//start 1.0.0.33
			app.controller('DmSanctionController', function($scope, $http,$window,$filter,$rootScope ) {
				
				$scope.disableAfterFstLvl="";
				$scope.loi_disabled = 'Y';  //Add by 1.0.0.32
				
				if(!angular.isUndefined(vendorLoiPoDtlList)){
				$scope.vendorLoiPoDtlList=vendorLoiPoDtlList != null?vendorLoiPoDtlList:[];
			    }	
				
				//Start 1.0.0.32
				angular.forEach($scope.vendorLoiPoDtlList, function (vendorDtl, index) {
					if (vendorDtl.IS_ASSET_VENDOR == 'Y' && vendorDtl.GEN_COVERING_LETTER_LOI === 'Y') {
						$scope.loi_disabled='N';
					}
			       
			    });
				
				//End 1.0.0.32
				
				$scope.asset_catagory = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ASSET_CATEGORY_ID;
				$scope.checkTrfCase = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].TRANSFER_DM_CODE !=null ? true:false ;
				
				// 1.0.0.37 start
				// showMlaSection is driven by losConstants.properties key: los.creditDecision.mlaSection.assetCategoryIds
				$scope.showMlaSection = mlaSectionAssetCatArr.indexOf($scope.asset_catagory) !== -1;
				// mlaDateEditable driven by losConstants.properties key: los.creditDecision.mlaDate.editable
				$scope.mlaDateEditable = (mlaDateEditable === 'Y');
				// 1.0.0.37 end
				
				if(!angular.isUndefined(userTypeTemp) ||  userTypeTemp != null){
				$scope.userType=userTypeTemp;
				}
				
				$scope.syncLoiWithPo = function(index) {
					 var selectedLoiTermsCond = $scope.vendorLoiPoDtlList[index].GEN_LOI_WITH_TERMS_COND;
					    $scope.vendorLoiPoDtlList[index].GEN_PO_WITH_TERMS_COND = selectedLoiTermsCond;
					    //GEN_PO_WITH_TERMS_COND
				};
				
				$scope.restrictKeyPoloi=function()
				{
					var keycode = event.keyCode ? event.keyCode : event.which;
					if (keycode == 126 || keycode == 44 || keycode == 47 || keycode == 92 || keycode ==94 || keycode == 37 || keycode ==35 || keycode ==46 || keycode ==36 || keycode ==64 || keycode ==42 || keycode ==58 || keycode ==59 || keycode ==60 || keycode ==62 || keycode ==63 || keycode ==124 || keycode ==40 || keycode ==41 || keycode ==33 || keycode ==38 || keycode ==39 || keycode ==43 || 	keycode ==61  || keycode ==123 || keycode ==125  || keycode ==91 || keycode ==93 || keycode ==96){
					    event.preventDefault();
					}
					}// ~~,/\^% # . $ @   these special charecters restricted
				
				$scope.validatePoLoi = function() {
					angular.forEach($scope.vendorLoiPoDtlList, function(vendorDtlItr, index) {
						// Check if GEN_COVERING_LETTER_LOI or GEN_COVERING_LETTER_PO is 'Y'
						if (vendorDtlItr.GEN_COVERING_LETTER_LOI === 'Y' || vendorDtlItr.GEN_COVERING_LETTER_PO === 'Y') {
							if (vendorDtlItr.PI_QUOTATION_NO == "" || vendorDtlItr.PI_QUOTATION_NO == undefined) {
								tempData.errorMessages = tempData.errorMessages + "\nPI/Quotation No. MUST BE SPECIFIED.";
							}
						}
					});
				};
				 window.validatePoLoi = $scope.validatePoLoi;  
				 
				 
				 $scope.saveTableDataPoLoi = function () {
					    let allRowData = [];

					    angular.forEach($scope.vendorLoiPoDtlList, function (vendorDtl, index) {
					        // Accessing values directly from the vendorDtl object
					        let vendorPoDtlId = vendorDtl.VENDOR_PO_DTL_ID!=undefined? vendorDtl.VENDOR_PO_DTL_ID:""; 
                        let vendorId = vendorDtl.VENDOR_ID!=undefined? vendorDtl.VENDOR_ID:""; 
                        let piQuotationNo = vendorDtl.PI_QUOTATION_NO!=undefined? vendorDtl.PI_QUOTATION_NO:""; 
                        let coveringLetterLoi = vendorDtl.GEN_COVERING_LETTER_LOI!=undefined? vendorDtl.GEN_COVERING_LETTER_LOI:""; 
                        let coveringLetterPo = vendorDtl.GEN_COVERING_LETTER_PO!=undefined? vendorDtl.GEN_COVERING_LETTER_PO:""; 
                        let loiWithTermsCond = vendorDtl.GEN_LOI_WITH_TERMS_COND!=undefined? vendorDtl.GEN_LOI_WITH_TERMS_COND:""; 
                        let poWithTermsCond = vendorDtl.GEN_PO_WITH_TERMS_COND!=undefined? vendorDtl.GEN_PO_WITH_TERMS_COND:""; 
					        let statusPoLoi = "A";

					        // Concatenating values in the required format
					        let rowData = [
					            vendorPoDtlId,
					            vendorId,
					            piQuotationNo,
					            coveringLetterLoi,
					            coveringLetterPo,
					            loiWithTermsCond,
					            poWithTermsCond,
					            statusPoLoi
					        ].join('~'); 

					        // Add to allRowData array
					        allRowData.push(rowData);
					    });

					    // Join all rows with ^ and return
					    return allRowData.join('^');
					};

					window.saveTableDataPoLoi=$scope.saveTableDataPoLoi;
					//end 1.0.0.33
					//Start 1.0.0.32
					$scope.generateLoi = function() {
						var t= '<bean:write name="losSessionInformationDTO" property="prospectNo"/>';
						var limtId='<bean:write name="losSessionInformationDTO" property="limitId"/>';
						 var screenid=<%= request.getAttribute("screenId")%>
					      var url="";
					      var loiReportName="";
					      var encodedFileName="";
					      var vendorId=document.getElementById('vendorId').value;
					      angular.forEach($scope.vendorLoiPoDtlList, function(vendorDtlItr, index) {
					    	  if($scope.asset_catagory =='1000000003')  //Add by 1.0.0.35
						    	  {
									if (vendorDtlItr.VENDOR_ID == vendorId) {
										loiReportName=vendorDtlItr.LOI_FILE_NAME;
										encodedFileName = encodeURIComponent(loiReportName);
									}
						    	  }	
							});
					    if(screenid=="1000000207")
					    {
					      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId="+screenid+"&actionId=1100106551&limitId="+limtId+"&limitFlag=Y&viewHeaderFlag=Y";//1.0.0.0.6
					                 
					    }else
					    {
					      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId=1200109200&actionId=1200109200&mode=R&actionName=LETTER_OF_INTENT_EQP&viewHeaderFlag=Y&removeSession=Y&LOI_FILE_NAME="+encodedFileName+"&searchCriteria=DM_CODE~VARCHAR2~=~'"+t+"'"; //1.0.0.0.6   
					    }
						var self=window.open(url,"Reports","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
					};

					$scope.changeGenLoi = function(index) {
						if($scope.vendorLoiPoDtlList[index].GEN_COVERING_LETTER_LOI=='Y')
							{
							$scope.loi_disabled='N';
							}
						else
							{
							$scope.loi_disabled='Y';
							}
					};
					
					$scope.generatePO = function() {
						var t= '<bean:write name="losSessionInformationDTO" property="prospectNo"/>';
						var limtId='<bean:write name="losSessionInformationDTO" property="limitId"/>';
						 var screenid=<%= request.getAttribute("screenId")%>
					      var url="";
					      var loiReportName="";
					      var encodedFileName="";
					      var vendorId=document.getElementById('vendorId').value;
					      angular.forEach($scope.vendorLoiPoDtlList, function(vendorDtlItr, index) {
					    	  if($scope.asset_catagory =='1000000003')
								{
									if (vendorDtlItr.VENDOR_ID == vendorId) {
										loiReportName=vendorDtlItr.PO_FILE_NAME;
										encodedFileName = encodeURIComponent(loiReportName);
									}
								}
							});
					    if(screenid=="1000000207")
					    {
					      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId="+screenid+"&actionId=1100106551&limitId="+limtId+"&limitFlag=Y&viewHeaderFlag=Y";//1.0.0.0.6
					                 
					    }else
					    {
					      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId=1200109103&actionId=1200109103&mode=R&actionName=PO_REPORT&viewHeaderFlag=Y&removeSession=Y&DSFlag="+dsFlag+"&vendorId="+vendorId+"&LOI_FILE_NAME="+encodedFileName+"&searchCriteria="; //1.0.0.0.6   
					    }
						var self=window.open(url,"Reports","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
						 
					};
					
					//End 1.0.0.32
				
			});
			
	</script>
    
</head>

<body onload="reset(); disableRejectCode(); checkbtnSection();" id="creditDetailId" ng-controller="DmSanctionController as ctrl" ng-app="losCreditDecisionApp"><!-- 1.0.0.33 -->
<!-- 1.0.0.36 start --->
<% if("1000000086".equals(request.getParameter("screenId"))) { %>
<div id="loading" style="display:none;">
	<img id="loading-indicator" src="images/prossessBar.gif" alt="Loading..." />
</div>
<% } %>
<!-- 1.0.0.36 end -->
<html:form action="creditDecision.do" method="Post">&nbsp; 
		<html:hidden property="flag" />
		<html:hidden property="sHidRoi" />
		
	<html:hidden property="sBusinessDate" />
	<input type="hidden" name="sAppDate" id="sAppDate">
	<input type="hidden" name="sDisbDate" id="sDisbDate">
	<input type="hidden" name="prospectNo" value='<bean:write name="losSessionInformationDTO" property="prospectNo"/>'>
	<input type="hidden" name="hdn_sanctionDetails"/>
	
	<html:hidden property="sActionByCRO" styleId="sActionByCRO"></html:hidden>
	<html:hidden property="sCRRemark" styleId="sCRRemark"></html:hidden>
	<html:hidden property="sRejectCode" styleId="sRejectCode"></html:hidden>
	<html:hidden property="sSNo" styleId="sSNo12"></html:hidden>
	<html:hidden property="sDecisonDate" styleId="sDecisonDate"></html:hidden>
	<html:hidden property="sdAmtExemptFlg" /><!-- 1.0.0.22 -->
	<html:hidden property="sdExistFlg" /><!-- 1.0.0.22 -->
	<html:hidden property="beneAuthExemptflgTemp"/>   <!-- Add by 1.0.0.29  -->
	<html:hidden property="leiReasonFlag"/>  <!-- 1.0.0.31 -->
	<html:hidden property="leiExistsFlag"/>  <!-- 1.0.0.31 -->
	
	<!--changes by 1.0.0.18 for childWindowFlg start  -->
	<logic:notEmpty name="childWindowFlg">
		<logic:equal name="childWindowFlg" value="Y">
		   <%@include file="../common/historyHeader.jsp"%>
		</logic:equal>
	</logic:notEmpty>
	<logic:empty name="childWindowFlg" > 
	  <%@include file="../common/header.jsp"%>
	 </logic:empty>
	<!--changes by 1.0.0.18 for childWindowFlg end  --> 
		  <!-- 1.0.0.2 start -->
		<logic:notEmpty name="ajaxCall" >
	        <logic:equal name="ajaxCall" value="N">
				<%@include file="../common/subHeaderViewer.jsp"%>
				<jsp:include page="../common/customerServiceMenu.jsp" />
			</logic:equal>
		</logic:notEmpty>
	
	
	  
	  
		<logic:empty name="ajaxCall">
		
		  <!-- 1.0.0.0.1 ravi start -->
		 <%if(session.getAttribute("entityId")!=null && (session.getAttribute("entityId").toString().equalsIgnoreCase("1000000004") || session.getAttribute("entityId").toString().equalsIgnoreCase("1000000006") || session.getAttribute("entityId").toString().equalsIgnoreCase("1000000007")))
			   {
			   %>
		<%@include file="../limit/subHeaderLimit.jsp"%>
		<%}else{ %>
		
		<!--changes by 1.0.0.18 for childWindowFlg start  -->
		<logic:notEmpty name="childWindowFlg">
			<logic:equal name="childWindowFlg" value="Y">
			   <%@include file="../quotation/childSubHeader.jsp"%>
			</logic:equal>
		</logic:notEmpty>
		<logic:empty name="childWindowFlg" > 
		   <%@include file="../common/subHeaderPrivs.jsp"%>
		</logic:empty>
		<!--changes by 1.0.0.18 for childWindowFlg end  -->
		
		<%} %> 
		<!-- 1.0.0.0.1 ravi end -->
		<jsp:include page="menu.jsp" flush="false" />
		
		</logic:empty>
		  <!-- 1.0.0.2 end -->
		  <logic:notEqual name="entityId" value="1000000008">
		<logic:notEmpty name="StaticInfo">
			<jsp:include page="../common/staticinfo.jsp" flush="false" />
      	</logic:notEmpty>
      	</logic:notEqual>
      	<%-- 1.0.0.3.1 start --%>
      	<div id="REFRESHBTN" style="display:none">
	 
	    </div>
	    <%-- 1.0.0.3.1 end --%>

	 <div id="msg" class="activitycompleted" style="display: none;">
            	<font color="#2578e8"></font>
		</div>


	<font color="#990000"><b> <logic:notEmpty
		name="prospectEditByOtherUser">
		<bean:write name="prospectEditByOtherUser" />
	</logic:notEmpty> </b> </font>
        <!--changes by 1.0.0.18 for childWindowFlg start  -->	
	<logic:empty name="childWindowFlg" > 
		   <div   id="vetiTd" >
			<%@ include file="../vmenu/menu.jsp" %>
			</div>
			<div  class="toggling">
				<%@ include file="../vmenu/vmenuTgl.jsp" %>
			</div>
	</logic:empty>
        <!--changes by 1.0.0.18 for childWindowFlg end  -->

<!-- staticinfo added by nishant for dm sanction -->	
		
		<logic:equal name="entityId" value="1000000008">
		 <logic:notEmpty name="staticInfoDtl">
			  <%@include file="../quotation/quotationStaticInfo.jsp" %>
	  	</logic:notEmpty>
	 	</logic:equal>
	 	
	 	

<div class="container-fluid clearfix">

<logic:equal name="entityId" value="1000000008">
		<!-- 1.0.0.22 add start -->
		<div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12" style="font-size: 16">
			<bean:message bundle="quotationApplicationResources" key="qt.asset.SDPaymentDtl"/>
	    </div>
	    
	    <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
	    	<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><bean:message bundle="quotationApplicationResources" key="qt.asset.SecurityDeposit"/></div>
	    	<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
	    		<select name="onlinePaymentType" class = 'text_header_cost' id="ONLINE_PAYMENT_TYPE"  onchange="disabeldInitiateBtn()">
				</select>
	    	</div>
	    	
	    	<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><input type ="button" class="btn btn-primary btn-sm" value="INITIATE" id="initiateBtn" style="width:195px;" onclick="initiatePayment()" /></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><input type ="button" class="btn btn-primary btn-sm" value="UPDATE PAYMENT STATUS" id = "updatePmntBtn" style="width:195px;" onclick="updatePayment()" /></div>
			<!-- <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" id="statusDiv"></div>{{user.ONLINE_PAYMEN_STATUS}} -->
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><a href="#" onclick="getHistScreen()">Details</a></div>
	    	
	    </div>
	    </logic:equal>
		<!-- 1.0.0.22 add end -->

<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
	<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
		<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
		  
			<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
				
				
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
					
						<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
						<logic:notEqual name="entityId" value="1000000007"><!-- code committed by apurva for lease UAT bug 1.0.0.0.4-->
						<logic:notEqual name="entityId" value="1000000006">
						<div class=" legend col-lg-12 col-md-12 col-sm-12 col-xs-12"><bean:message
							bundle="losApplicationResource"
							key="los.creditDecision.ProspectStatusChange" /> </div>
						<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message
											bundle="losApplicationResource"
											key="los.creditDecision.SetApplicantionStatus" /> <br>
										</div>    <!-- ravi start -->
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6 screenIDClass" ><html:select property="screenID" style="width:130px"  >
											<html:option value="">SELECT</html:option>
											<logic:notEmpty name="colGoToListDTOs">
												<html:options collection="colGoToListDTOs"
													property="masterId" labelProperty="masterName" />
											</logic:notEmpty>
										</html:select> &nbsp;<input type="button"  class="btn btn-primary btn-sm" name="goToBack"
											value="GO" onclick="javascript:changeStatus();" /> <br>
										</div>   <!-- ravi end -->
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
										   <div id="investChecklist" style="display:none;border:none;">
																															
																			<a href="#" onclick="OpenChecklist();"> 
																			Checklist </a>	
																															
															
										   </div>
										</div>
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
										   <div id="openReport" style="display:none;border:none;">
																															
																			
																			<a href="#" onclick="OpenReport();"> 
																			Report</a>													
															
										   </div>
										</div>
										 <logic:notEmpty name ="customerEntity">
										 <logic:equal name ="customerEntity" value="CORPORATE">
										  <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >									  
											<div id="ratioAnalysisReport" style="display:block;border:none;">					
												<a href="#" onclick="OpenRatioAnalysisReport();"> Ratio Analysis Report</a>													
										 	</div>
										</div>
										</logic:equal>
										</logic:notEmpty>
									
										</div>
										</logic:notEqual>
										</logic:notEqual>
						</div>
					

         <% 
                 
		   if(("N").equals((String)request.getAttribute("CamFlag")))
       			{%>
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
					<div class=" legend col-lg-12 col-md-12 col-sm-12 col-xs-12"><bean:message
							bundle="losApplicationResource"
							key="los.creditDecision.CreditDecisions" /> </div>
						<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
							
							
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<bean:message bundle="losApplicationResource"
									key="los.creditDecision.DecisionStatus" />
								</div>
								
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><html:select property="creditDecisionStatus" style="width:170px"
									onchange="javascript:blockReject(this);">
									<html:option value="0">SELECT</html:option>
									<logic:notEmpty name="colCreditDecisionStatusListDTOs">
										<html:options collection="colCreditDecisionStatusListDTOs"
											property="masterId" labelProperty="masterDisplayName" />
									</logic:notEmpty>
								</html:select> 
								</div>
								
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.SanctionedAmount" />
								</div>
							
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><html:text property="sanctionedAmount" style="text-align: right;"
									size="20" maxlength="13" readonly="true" />
								</div>
								
							 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.RejectCode" />
								</div>
								
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><html:select property="creditReject"
									style="width: 131px; ">
									<html:option value="0">SELECT</html:option>
									<logic:notEmpty name="colCreditRejectCodeDTOs">
										<html:options collection="colCreditRejectCodeDTOs"
											property="masterId" labelProperty="masterName" />
									</logic:notEmpty>
								</html:select>
								</div>
							
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.decisionDateTime" />
								</div>
								
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><html:text
									property="decisionDateTime" readonly="true" style="Width:100px"></html:text>
								<a href='#' style="text-decoration: none"
									onClick="cal19.select(document.forms[0].decisionDateTime,'decisionDateTime_link','dd-NNN-yyyy'); return false;"
									NAME="decisionDateTime_link" ID="decisionDateTime_link"
									title='Calendar'><i class="fa fa-calendar" aria-hidden="true" style="margin-top: 5px;" ></i> </a></div>
						
							 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<bean:message bundle="losApplicationResource"
									key="los.creditDecision.Remarks" />
								</div>
								
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><html:textarea property="remark" cols="60" onblur="javascript:checkRemark(this,'Sanction Detail Description');" /><br>
								</div>
								
								
								 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><input type="button" class="btn btn-primary btn-sm"
									style="visibility: hidden" value="ADD" name="add"
									onclick="javascript:updateInsertCreditDecision();" />
								<input type="button" class="btn btn-primary btn-sm"
									style="visibility: hidden" value="RESET" name="clear"
									onclick="javascript:resetForm()" /> <br>
								</div>
						</div>
					</div>
					<%
			}
			%>
			<% 
		 
		   if(("N").equals((String)request.getAttribute("CamFlag")))
       			{%>
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
						<table width="100%">
							<tr class="list_header">
								<th align="left" width="20%"><bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.DecisionStatus.title" /><br>
								</th>
								<th align="left" width="20%"><bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.RejectCode.title" /><br>
								</th>
								<th align="left" width="20%"><bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.SanctionAmt.title" /><br>
								</th>

								<th align="left" width="20%"><bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.ApprovedBy.title" /><br>
								</th>
								<th align="left" width="20%"><bean:message
									bundle="losApplicationResource"
									key="los.creditDecision.ApprovedDate.title" /><br>
								</th>

							</tr>
							<logic:notEmpty name="colCreditDecisionListDTOs">
								<%
													i = 0;
													int counter = 0;
													int totalElement = 0;
												%>
								<logic:iterate id="itecolCreditDecisionListDTOs"
									name="colCreditDecisionListDTOs">
									<logic:notEmpty name="itecolCreditDecisionListDTOs"
										property="remark">
										<input type="hidden" name="moreRemarks"
											value="<%out.println(((CreditDecisionDTO)itecolCreditDecisionListDTOs).getRemark());%>" />
									</logic:notEmpty>
									<logic:empty name="itecolCreditDecisionListDTOs"
										property="remark">
										<input type="hidden" name="moreRemarks" value="" />
									</logic:empty>

									<%
														if (counter == 0)
														{
													%>
									<tr class="tr_list_alternate1">
										<td align="left"><a
											href="javascript:editCreditDecision('<bean:write name="itecolCreditDecisionListDTOs" property="creditRejectCode"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="sanctionedAmount"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="remark"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="decisionDateTime"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="decisionBy"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionId"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionProspectId"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionValue"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="createdBy"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="createdDateTime"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="updatedBy"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="updatedDateTime"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="status"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditRejectName"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionStatus"/>');">
										<bean:write name="itecolCreditDecisionListDTOs"
											property="creditDecisionStatusName" /> </a> <br>
										</td>
										<td align="left"><html:hidden property="decisionBy" /> <html:hidden
											property="creditDecisionId" /> <html:hidden
											property="creditDecisionProspectId" /> <html:hidden
											property="creditDecisionValue" /> <html:hidden
											property="createdBy" /> <html:hidden
											property="createdDateTime" /> <html:hidden
											property="updateBy" /> <html:hidden property="updateDateTime" />
										<html:hidden property="status" /> <bean:write
											name="itecolCreditDecisionListDTOs"
											property="creditRejectName" /> <br>
										</td>
										<td style="text-align: right;"><bean:write
											name="itecolCreditDecisionListDTOs"
											property="sanctionedAmount" /> <br>
										</td>

										<td align="left"><bean:write
											name="itecolCreditDecisionListDTOs" property="createdByName" />
										<br>
										</td>
										<td align="left"><bean:write
											name="itecolCreditDecisionListDTOs"
											property="createdDateTime" /> <br>
										</td>

									</tr>
									<%
														} 
														else
														 {
													%>
									<tr class="tr_list1">
										<td align="left"><a
											href="javascript:editCreditDecision('<bean:write name="itecolCreditDecisionListDTOs" property="creditRejectCode"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="sanctionedAmount"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="remark"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="decisionDateTime"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="decisionBy"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionId"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionProspectId"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionValue"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="createdBy"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="createdDateTime"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="updatedBy"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="updatedDateTime"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="status"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditRejectName"/>',
																													'<bean:write name="itecolCreditDecisionListDTOs" property="creditDecisionStatus"/>');">
										<bean:write name="itecolCreditDecisionListDTOs"
											property="creditDecisionStatusName" /> </a> <br>
										</td>
										<td align="left"><html:hidden property="decisionBy" /> <html:hidden
											property="creditDecisionId"  /> <html:hidden
											property="creditDecisionProspectId"  /> <html:hidden
											property="creditDecisionValue" /> <html:hidden
											property="createdBy" /> <html:hidden
											property="createdDateTime" /> <html:hidden
											property="updateBy" /> <html:hidden property="updateDateTime" />
										<html:hidden property="status" /> <bean:write
											name="itecolCreditDecisionListDTOs"
											property="creditRejectName" /> <br>
										</td>
										<td align="left"><bean:write
											name="itecolCreditDecisionListDTOs"
											property="sanctionedAmount" /> <br>
										</td>

										<td align="left"><bean:write
											name="itecolCreditDecisionListDTOs" property="createdByName" />
										<br>
										</td>
										<td align="left"><bean:write
											name="itecolCreditDecisionListDTOs"
											property="createdDateTime" /> <br>
										</td>

									</tr>
									<%
														}
																			counter = i % 2;
																			i++;
																			totalElement++;
													%>
								</logic:iterate>
							</logic:notEmpty>
						</table>
					</div>
			<%
			}
			%>
			
			<% if(("Y").equals((String)request.getAttribute("CamFlag")))
       			{%>
       			
	
	<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id="idHideDivForGroupLimit" style="display: none;">
	<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis1">
		<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
					 
					 <div class=" col-lg-6 col-md-6 col-sm-12 col-xs-12">
						 <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
							 <div class=" legend col-lg-12 col-md-12 col-sm-12 col-xs-12">
							 <bean:message bundle="losApplicationResource" key="los.creditDecision.legend.LoanDetail"></bean:message>
							 </div>
							 <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" style="height:140px;overflow: auto;">	
								<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id="loanDetailTable">
							
												
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
													<%--  <bean:message bundle="losApplicationResource" key="los.creditDecision.LoanAmtrqt"/>  --%>
													Loan Amt Requested 
													<%--  <bean:message bundle="losApplicationResource" key="los.common.inrs" /> --%></div>
													
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text  property="sLoanAmt" styleId="sLoanAmt" readonly="true" />
													</div>
													
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.TenorRqt"></bean:message></div>
													
													  <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text property="sTenor"  styleId="sTenor" disabled="true" />
													</div>
											
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.ChannelType"></bean:message></div>
														
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:hidden property="sChannelType"/>
														<select name="sourceChannelType" id="sourceChannelType" style="width:125px" onchange="return(clickSrcAgencyType(this))">
															<option value="0"><bean:message bundle="losApplicationResource" key="los.common.select"/></option>
														</select>
														</div>
					  									
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.ChannelName"></bean:message></div>
														
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:hidden property="sChannelName"/>
														<select name="sourceChannelName" id="sourceChannelName" style="width:125px" onchange="return(clickSrcAgency(this))">
															<option value="0"><bean:message bundle="losApplicationResource" key="los.common.select"/></option>
														</select>
														</div>
			
													
												
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.AgentName"></bean:message></div>
														
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:hidden property="sAgentName"/>
														<select  name="sourceAgentName"  style="width:125px">
															<option value="0"><bean:message bundle="losApplicationResource" key="los.common.select"/></option>
														</select>
														</div>
														
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.DateofPD"></bean:message></div>
													
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
															<html:text property="sDateOfPD" styleId="sDateOfPD" disabled="true"/>
															
														</div>
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"   id="emptype"><bean:message bundle="losApplicationResource" key="los.creditDecision.EmpType"></bean:message></div>
														
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
															<html:text property="sEmpTypeCAM" styleId="sEmpTypeCAM"  disabled="true">
																															
																										
															</html:text>
														</div>
											
											  <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  style="display: none;"><bean:message bundle="losApplicationResource" key="los.creditDecision.SpecialTermsConditions"></bean:message></div>
											
											 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  style="display: none;">
											<html:textarea  property="sSplTrmsCond" styleId="sSplTrmsCond" rows='2' cols='40' /></div>	
													
							</div>
							</div>
						</div>
						
					</div>
				
				
				
				
				
				
				<div class=" col-lg-6 col-md-6 col-sm-12 col-xs-12" id="additionalTermsTd">				
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
					<!-- <div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12">Additional Sanction Terms and Conditions</div> -->
							<div class="legend legendFloat col-lg-12 col-md-12 col-sm-12 col-xs-12" style="padding-top: 1px;">
								
							<div class="col-lg-8 col-md-8 col-sm-8 col-xs-8">
								ADDITIONAL SANCTION TERMS AND CONDITIONS
							</div>
							<div class="col-lg-4 col-md-4 col-sm-4 col-xs-4 main_body text-right">
								<input type="button" class="btn btn-primary btn-sm" name="add" value="ADD"
								onclick="addNewRow();setToolTip();" id='additionalTermsAddBtn'/>
								 <%if(rows==1){ %>
								   <input type="button" class="btn btn-primary btn-sm" id="removeBtn" name="remove" disabled="disabled" value="Remove Selected" onclick="deleteRow()" />
								<%}else{ %>
							      <input type="button" class="btn btn-primary btn-sm" id="removeBtn" name="remove" value="Remove Selected" onclick="deleteRow()" /> 
								<%} %>
							</div>
						</div>
				<div id="docDiv" name="docDiv" style="display:-moz-grid;height:117px;overflow-y: auto;">
					<table width="100%" class="main_body" border="0" id="documentDataTable">
					<tr >
						<% int count=0; %>
						 <logic:notEmpty name="colSanctionDetailDTOs">
							<logic:iterate id="iteDocumentEntryDTOs" name="colSanctionDetailDTOs">
									
								
								<tr id='rowId<%=rows %>' class="tr_list">
								    <td width="45px"><input name='delete' type='checkbox' value='<%out.println(rows);%>'  onclick="selectedRows(this,'<%=rows %>');"/><input type="hidden" id="docId<%=rows %>" /> </td>
								    <td align="left"><textarea rows="1" cols="65" name="remarks" id="remarks<%=rows %>" onblur="checkRemark(this,'Description');"></textarea></td>
								
								</tr>	
								   
							  <script>
							        len=Number(len)+Number(1);
							         idCount=Number(idCount)+Number(1);
							         document.getElementById('docId'+<%=rows%>).value='<bean:write  name="iteDocumentEntryDTOs" property="colDocId"/>'	;
							         document.getElementById('remarks'+<%=rows%>).value='<bean:write  name="iteDocumentEntryDTOs" property="colRemarks"/>'	;
					                
					    		    
					         </script>
					         
								   	<%
					    	       	   rows= rows + 1;
						    		    
					    		   	%>
					    		   
					        </logic:iterate>
					        
					       
						 </logic:notEmpty>
								
			      </table>
			      </div>
			     <%--  	<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
							<input type="button" class="blueBotton" name="add" value="ADD"
								onclick="addNewRow();setToolTip();" id='additionalTermsAddBtn'/>
						
						  <!-- <td><input type="button" class="blueBotton" id="removeBtn" name="remove" value="Remove Selected" onclick="deleteRow()" /> </td> -->
						  <%if(rows==1){ %>
						   <input type="button" class="blueBotton" id="removeBtn" name="remove" disabled="disabled" value="Remove Selected" onclick="deleteRow()" />
						<%}else{ %>
					      <input type="button" class="blueBotton" id="removeBtn" name="remove" value="Remove Selected" onclick="deleteRow()" /> 
						<%} %>
				</div> --%>
				</div>
			    </div>
			  </div>
		</div>
	</div>
		  
			
			
			<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis2">
				</div>
		
									
		    
			
			<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis8">
				</div>
		
		
		
		  <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis3">
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
					<div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12">
					<bean:message bundle="losApplicationResource" key="los.creditDecision.legend.VerificationDetails"></bean:message>
					</div>
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id="verificationDetailsTable">
						<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
							<bean:message bundle="losApplicationResource" key="los.creditDecision.CreditBureau"></bean:message>
						</div>
											
											 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
												<html:select property="sCreditBreau"  styleId="sCreditBreau" style="width:140px">
													<html:option value="0">SELECT</html:option>
													<logic:notEmpty name="CREDITBUREAU">
													<html:options collection="CREDITBUREAU" property="masterId"	labelProperty="masterName" />
													</logic:notEmpty>
												</html:select>	
											</div>
											<div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv">
												Cr Bureau ...
												<span style="display:none;">
												<bean:message bundle="losApplicationResource" key="los.creditDecision.CrBureauClarification"></bean:message>
												</span>
											</div>
											
											 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
												<html:textarea  property="sCreditBreauCCL" styleId="sCreditBreauCCL" rows='2' cols='40'  />
											</div>
											
											
									
											
											 <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6">
											 	<bean:message bundle="losApplicationResource" key="los.creditDecision.ResidenceFI"></bean:message>
											 </div>
											
											 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
													<html:select property="sResdFI" styleId="sResdFI" style="width:140px" >
													<html:option value="0">SELECT</html:option>	
													<logic:notEmpty name="RESIDENCEFI">
													<html:options collection="RESIDENCEFI" property="masterId"	labelProperty="masterName" />
													</logic:notEmpty>
													</html:select>
													
												</div>
												
											 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.RsdFIClrany"></bean:message></div>
												
											 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
													<html:textarea  property="sResdFICCL" styleId="sResdFICCL" rows='2' cols='40' />
												</div>	
												
											 <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6">
											 	<bean:message bundle="losApplicationResource" key="los.creditDecision.GradingScore"></bean:message>
											 </div>
											
											 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
												<html:text property="sGradingScore"  styleId="sGradingScore" readonly="true" />
											</div>
					</div>
				<!-- 	</div> -->
				</div>
			</div>
			
			<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis4">
			
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
				<div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12">
				<bean:message bundle="losApplicationResource" key="los.creditDecision.legend.EligibilityCalculator"></bean:message></div>
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id='eligibilityCalculatorTable'>
					
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.GrossTotalINC"></bean:message></div>
									
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text property="sIncGrossTTL"  styleId="sIncGrossTTL" readonly="true"/>
										</div>
										
										<div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv">
											Business Expe...
											<span style="display:none;">
											<bean:message bundle="losApplicationResource" key="los.creditDecision.BusinessExpenses"/>
											<bean:message bundle="losApplicationResource" key="los.common.inrs" />
											</span>
										</div>
										
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text  property="sExpBuss" styleId="sExpBuss" readonly="true"/>
										</div>
										 <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv">
										 	Instl for...
										 	<span style="display:none;">
										 	<bean:message bundle="losApplicationResource" key="los.creditDecision.EMIforbusinessloans"></bean:message>
										 	</span>
										 </div>
									
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text property="sEmiBuss"  styleId="sEmiBuss" readonly="true"/>
										</div>
								
										<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<bean:message bundle="losApplicationResource" key="los.creditDecision.NetINC"></bean:message>
										</div>
											
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text property="sIncNet" styleId="sIncNet" readonly="true"/>
										</div>
                                        <!-- <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  id="house"></div> -->
                                         <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv" id="house1">
										 	Household exp... 
										 	<span style="display:none;">
										<bean:message bundle="losApplicationResource" key="los.creditDecision.Householdex"/> <bean:message bundle="losApplicationResource" key="los.common.inrs" />
										</span>
										</div>
										
										<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" id="house2">
												<html:text property="sExpHL" styleId="sExpHL" readonly="true" />											
										</div>
										 

										
										  <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv" id="perloan">
										 	EMI for per... 
										 	<span style="display:none;">
										 <bean:message bundle="losApplicationResource" key="los.creditDecision.EMIpersonalloans"></bean:message>
										 </span>
										 </div>
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  id="perloan1">
											<html:text property="sEMIPersLoan" styleId="sEMIPersLoan" readonly="true" />												
										</div>
										 
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
										 	
										 	<bean:message bundle="losApplicationResource" key="los.creditDecision.AssessedsurplusINC"></bean:message>
										 	
										 </div>
										
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
												<html:text property="sSurplusAssd"  styleId="sSurplusAssd" readonly="true"/>
												
											</div>
											
											
										 <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6"> <bean:message bundle="losApplicationResource" key="los.creditDecision.TotalSurplusINC"  ></bean:message></div>
											
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
												<html:text property="sSurplusTTL" styleId="sSurplusTTL" readonly="true"/>
											</div>
											
											
											 
										  <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv" id="cl">
										 	Clubbed INC of... 
										 	<span style="display:none;">
											 
											 <bean:message bundle="losApplicationResource" key="los.creditDecision.ClubbedINCfamilyMembers"></bean:message>
											 </span>
											 </div>
											 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  id="cl1">
													<html:text property="sIncClbdFamily" styleId="sIncClbdFamily" readonly="true"/>											
											</div>
											 
											
								
										<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
										<bean:message bundle="losApplicationResource" key="los.creditDecision.Contingency"></bean:message></div>
										
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
												<html:text property="sContGency" styleId="sContGency"  onkeypress="isValidNumber()" onchange="calcDisbInc()"/>
												
											</div>
																					
										<div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv">
											Disposable INC...
											<span style="display:none;">
											<bean:message bundle="losApplicationResource" key="los.creditDecision.DisposableINCEMI"></bean:message>
											</span>
										</div>
										
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
												<html:text property="sIncDisbEMI" styleId="sIncDisbEMI" readonly="true"/>
											</div>
							</div>
						</div>
			</div>
			
			<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis5">
				
				<div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12">
				<bean:message bundle="losApplicationResource" key="los.creditDecision.legend.EligibleEMIcalculation"></bean:message></div>
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id="eligibleEMIcalculationTable" >
					
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.IIRCAP"></bean:message></div>
										
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text property="sIIRCap"  styleId="sIIRCap" readonly="true"/>
										</div>
										 <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6 hoveryDiv"> 
										  	Eligible Loan ...
										  	<span style="display:none;">
										 		<bean:message bundle="losApplicationResource" key="los.creditDecision.EligibleLoanamt"/> <bean:message bundle="losApplicationResource" key="los.common.inrs" />
										 	</span>
										 </div>
									
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text property="sElegbleLoan" styleId="sElegbleLoan" readonly="true" />
											</div>
										 <div class="col-lg-1 col-lg-offset-1 col-md-1 col-md-offset-1 col-sm-3 col-xs-6"> <bean:message bundle="losApplicationResource" key="los.creditDecision.EligibleEMI"></bean:message></div>
										
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text property="sEmiElgbl"  styleId="sEmiElgbl" readonly="true" />
										</div>
								
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.Roundedoff"></bean:message></div>
										
										 <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
											<html:text property="sRoundOFF" styleId="sRoundOFF" readonly="true" />
											</div>

									
					 	
				</div>
			
			</div>
		</div>		
	 		
		<!-- ravi start code for dm sanction start -->
		<logic:equal name="entityId" value="1000000008">
		<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis1">
		<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
					 
					 <div class=" col-lg-6 col-md-6 col-sm-12 col-xs-12">
						 <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
							 <div class=" legend col-lg-12 col-md-12 col-sm-12 col-xs-12">
							 <!-- 1.0.0.11 start -->
							 <logic:equal name="entityId" value="1000000008">
							  <bean:message bundle="losApplicationResource" key="los.creditDecision.legend.LeaseDetail"></bean:message>
							
							 </logic:equal>
							 <logic:notEqual name="entityId" value="1000000008">
							 <bean:message bundle="losApplicationResource" key="los.creditDecision.legend.LoanDetail"></bean:message>
							 </logic:notEqual>
							 <!-- 1.0.0.11 end -->
							 </div>
							 <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" style="height:180px;overflow: auto;">	
								<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" >
							
												
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
													
													Lease <bean:message bundle="losApplicationResource" key="los.prospectEntry.Branch" />
												</div>
													
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text  property="dm_branch" styleId="dm_branch" readonly="true" />
													</div>
													
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.prospectEntry.SalesManager" /></div>
													
													  <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text  property="dm_relationshipManager" styleId="dm_relationshipManager" readonly="true" />
													</div>
													
													<!-- sTART 1.0.0.30 -->
													<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.prospectEntry.Implant" /></div>
													
													  <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text  property="dm_implant" styleId="dm_implant" readonly="true" />
													</div>
													<!-- END 1.0.0.30 -->
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.financeAmount" /></div>
														
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text  property="dm_financeAmount" style="text-align: right;" styleId="dm_financeAmount" readonly="true" />
														</div>
					  									
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.TenorRqt" /></div>
														
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text  property="dm_tenor" styleId="dm_tenor" style="text-align: right;" readonly="true" />
														</div>
			
													
												
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.prospectEntry.creditPeriod" /></div>
														
														 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
														<html:text  property="dm_creditPeriod" styleId="dm_creditPeriod" style="text-align: right;" readonly="true" />
														</div>
														
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" ><bean:message bundle="losApplicationResource" key="los.creditDecision.paymentToDealer" /></div>
													
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
															<html:text property="dm_paymentTodealer" style="text-align: right;" styleId="dm_paymentTodealer" disabled="true"/>
															
														</div>
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  ><bean:message bundle="losApplicationResource" key="los.creditDecision.expectedDeliveryDt" /></div>
														
													 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6" >
															<html:text  property="dm_expectedDeliveryDate" styleId="dm_expectedDeliveryDate"  />
															<a href="#" onclick="cal19.select(document.forms[0].dm_expectedDeliveryDate,'dm_expectedDeliveryDate_link','dd-NNN-yyyy'); return false;" name="dm_expectedDeliveryDate_link" id="dm_expectedDeliveryDate_link" title="Calendar" style="text-decoration: none"> <i class="fa fa-calendar" aria-hidden="true" style="margin-top: 5px;" ></i></a>
														</div>
											
											  <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  ><bean:message bundle="losApplicationResource" key="los.creditDecision.actualPoDt" /></div>
											
											 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >
											<html:text  property="dm_actualPODate" styleId="dm_actualPODate" />	
												<a href="#" onclick="cal19.select(document.forms[0].dm_actualPODate,'dm_actualPODate_link','dd-NNN-yyyy'); return false;" name="dm_actualPODate_link" id="dm_actualPODate_link" title="Calendar" style="text-decoration: none"> <i class="fa fa-calendar" aria-hidden="true" style="margin-top: 5px;" ></i></a>		
											</div>
											
											<!-- 1.0.0.22 add start -->
											<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >SD Amt Exempt</div>
											
											 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >
												<input type="checkbox" id = "sdAmtExemptFlg_temp">	
											</div>
											
											<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >SD Amt Exempt Reason</div>
											
											 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >
												<html:text  property="sdExemptReason" styleId="sdExemptReasonId" />	
											</div>
											<!-- start 1.0.0.31 -->
									
										 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >Override LEI details</div>
											<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >
												<input type="checkbox" id = "leiFlag">	
											</div>
											
											<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >Override LEI details Reason</div>
											
											 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >
												<html:text  property="leiReason" styleId="leiDetailReasonId" />	
											</div> 
											 
											<!-- end 1.0.0.31 -->
											<!-- Start by 1.0.0.29 -->
											<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >Override Beneficiary/Auth Signatory check</div>
											<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >
												<input type="checkbox" id = "benAuthFlg_temp">	
											</div>
											<div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >Override Beneficiary/Auth Signatory check Reason</div>
											
											 <div class="col-lg-3 col-md-3 col-sm-3 col-xs-6"  >
												<html:text  property="beneAuthExemptReason" styleId="beneAuthExemptReasonId" />	
											</div>
											<!-- End by 1.0.0.29 -->
											<!-- 1.0.0.22 add end -->
										
							</div>
							</div>
							
						</div>
						
					</div>
				
				
				
				
				
				
				<div class=" col-lg-6 col-md-6 col-sm-12 col-xs-12">				
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
					<!-- <div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12">Additional Sanction Terms and Conditions</div> -->
							<div class="legend legendFloat col-lg-12 col-md-12 col-sm-12 col-xs-12" style="padding-top: 1px;">
								
							<div class="col-lg-8 col-md-8 col-sm-8 col-xs-8">
								<bean:message bundle="losApplicationResource" key="los.creditDecision.sanctionTermsAndCond" />
							</div>
							<div class="col-lg-4 col-md-4 col-sm-4 col-xs-4 main_body text-right">
								<input type="button" class="btn btn-primary btn-sm" disabled="disabled"  name="add" value="ADD"
								/>
								
								   <input type="button" class="btn btn-primary btn-sm" name="remove" disabled="disabled" value="Remove Selected"  />
								
							</div>
						</div>
						<!-- 1.0.0.9 start  -->
						<div class="col-lg-8 col-md-8 col-sm-8 col-xs-8" style="margin-left: 80px;">
							
							<html:text  property="otherCondition" styleId="otherCondition" readonly="true" style="margin-bottom: 10px;" />
							
							</div>
							<!-- 1.0.0.9 End  -->
				     <div id="docDiv" name="docDiv" style="display:-moz-grid;height:117px;overflow-y: auto;">
					<table width="100%" class="main_body" border="0" >
					<%int c=1; %>
					 <logic:notEmpty name="termsAndCondtionInfoCol">
					
							<logic:iterate id="termsAndCondtionInfoCol" name="termsAndCondtionInfoCol">
					     <tr>
					     <td width="100px" style="text-align: center;">
					        <%=c %>
					     </td>
					     <td>
						   <bean:write  name="termsAndCondtionInfoCol" property="dm_termsAndCondition"/>
						 </td>		</tr>
						 <%c++; %>
						 </logic:iterate></logic:notEmpty>		
			      </table>
			      </div>
			    
				</div>
			    </div>
			    
			    <!--------------------------------- Vendor PI, LOI and PO Details section start by 1.0.0.33 --------------------->
	
  <fieldset ng-show="asset_catagory=='1000000003'"> <!-- Add by 1.0.0.35 -->
	<div class="legend legendFloat col-lg-12 col-md-12 col-sm-12 col-xs-12">
<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6 ">
<bean:message bundle="quotationApplicationResources" key="quotation.acquisition.piLoiPoDetails"/>
</div>
</div>
				<div class="col-lg-12 col-md-12 col-sm-12 col-xs-12" name="" style="" id="poLoiDetails"> 
				
					<div class="col-lg-12 col-md-12 col-sm-12 col-xs-12"></div>
					<table style="width: 100% !important;">
						<tr valign="top" class="list_header">	
							 
							<th width="1.5%" align="center"><bean:message bundle="quotationApplicationResources" key="quotation.acquisition.vendor" /></th> 
							<th width="2%" align="center"><bean:message bundle="quotationApplicationResources" key="quotation.acquisition.piQuotationNo" /></th>
							<th width="2%" align="center"><bean:message bundle="quotationApplicationResources" key="quotation.acquisition.generateLoi" /></th>
							<th width="2%" align="center"><bean:message bundle="quotationApplicationResources" key="quotation.acquisition.generatePo" /></th>
							<th width="2%" align="center"><bean:message bundle="quotationApplicationResources" key="quotation.acquisition.LoiTermsAndCond" /></th>
							<th width="2%" align="center"><bean:message bundle="quotationApplicationResources" key="quotation.acquisition.PoTermsAndCond" /></th>
						</tr>
						<tr ng-repeat="vendorDtlItr in vendorLoiPoDtlList">
						
						     <td width="10%">
						     <input  type="text"   id="VENDOR_NAME{{$index}}" title="{{vendorDtlItr.VENDOR_NAME}}" ng-model="vendorDtlItr.VENDOR_NAME" ng-disabled="true"   style="width:130px; text-align: left;"  />
						     
						     <input type="hidden" id="VENDOR_ID{{$index}}" ng-model="vendorDtlItr.VENDOR_ID"/> 
						     <input type="hidden" id="VENDOR_PO_DTL_ID{{$index}}" ng-model="vendorDtlItr.VENDOR_PO_DTL_ID"/>
						     </td>
						
			    			<td width="10%">
			    			<input  type="text" id="PI_QUOTATION_NO{{$index}}" title="" ng-model="vendorDtlItr.PI_QUOTATION_NO" ng-disabled="asset_catagory !='1000000003' || userType !='MKT' || checkTrfCase" maxlength = "15"  style="width:130px; text-align: right;" ng-keypress="restrictKeyPoloi()" onpaste="return false" />
			    			
			    			</td>
			    			<td width="10%">
			    			<select id="GEN_COVERING_LETTER_LOI{{$index}}" ng-model="vendorDtlItr.GEN_COVERING_LETTER_LOI" ng-init="GEN_COVERING_LETTER_LOI='N'" ng-disabled="asset_catagory !='1000000003' || vendorDtlItr.IS_ASSET_VENDOR!='Y' || userType !='MKT' || checkTrfCase" ng-change="changeGenLoi($index)" style="background-color:#ebf3ff;" >  <!-- Add changeGenLoi func calling by 1.0.0.32  --> 
			                 <!-- <option value="" selected>SELECT</option> -->
                             <option value="Y">YES</option>
                             <option value="N">NO</option>                                         
				              </select>
			    			</td>
			    			
			    			<td width="10%">
			    			<select id="GEN_COVERING_LETTER_PO{{$index}}" ng-model="vendorDtlItr.GEN_COVERING_LETTER_PO" ng-init="GEN_COVERING_LETTER_PO='N'" ng-disabled="asset_catagory !='1000000003' || userType !='MKT' ||checkTrfCase" ng-change="" style="background-color:#ebf3ff;" > 
			               <!--  <option value="" selected>SELECT</option> -->
                            <option value="Y">YES</option>
                            <option value="N">NO</option>                                         
				            </select>
			    			</td>
			    			
			    			<td width="10%">
			    			<select id="GEN_LOI_WITH_TERMS_COND{{$index}}" ng-model="vendorDtlItr.GEN_LOI_WITH_TERMS_COND" ng-init="GEN_LOI_WITH_TERMS_COND='N'" ng-disabled="asset_catagory !='1000000003' || userType !='MKT' || vendorDtlItr.GEN_COVERING_LETTER_LOI=='N' || checkTrfCase" ng-change="syncLoiWithPo($index)" style="background-color:#ebf3ff;" > 
                             <option value="Y">YES</option>
                             <option value="N">NO</option>                                        
				             </select>
			    			</td>
			    			
			    			<td width="10%">
			    			<select id="GEN_PO_WITH_TERMS_COND{{$index}}" ng-model="vendorDtlItr.GEN_PO_WITH_TERMS_COND" ng-init="GEN_LOI_WITH_TERMS_COND='N'" ng-disabled="asset_catagory !='1000000003' || userType !='MKT' || vendorDtlItr.GEN_COVERING_LETTER_PO=='N' || checkTrfCase"  ng-change="" style="background-color:#ebf3ff;" > 
                             <option value="Y">YES</option>
                             <option value="N">NO</option>                                        
				             </select>
			    			</td>
			    			
			    			
			    			
		    						
		    			</tr>
			    	</table>
			    </div>
	</fieldset>
	
	<!--------------------------------- Vendor PI, LOI and PO Details section end by 1.0.0.33 --------------------->
			    <!--end 1.0.0.33  -->
			    
			    <!-- add start 1.0.0.20 -->
						<div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
							<logic:equal name="entityId" value="1000000008">
							<div class=" legend col-lg-12 col-md-12 col-sm-12 col-xs-12">
							  <bean:message bundle="losApplicationResource" key="los.creditDecision.legend.LimitDetails"></bean:message>
							</div>
							
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">Limit Edit</div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
									<html:select property="limitEditFlag" styleId="limitEditId" onchange="toggleLimitLov()" style="width:140px">
												<html:option value="N">No</html:option>
												<html:option value="Y">Yes</html:option>
									</html:select>
								</div>
								
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><bean:message bundle="quotationApplicationResources" key = "quotation.dmApplicant.limitCode" /></div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
									<html:hidden property="hid_limitId" styleId="hid_limitId"/>
									<html:text property="limitCode" styleId="limitCode" style="background-color:#ebf3ff;" maxlength="15"    readonly="true" /> 
									<input type="button" class="btn btn-primary btn-sm" name="btndealerName" id="btnLimitEdit" disabled="true"  value="..."   onclick="limitChooser('CUSTOMER LIMIT');">
								</div>
								<div id="limitDetailsSecID">														
									<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><bean:message bundle="quotationApplicationResources" key = "quotation.dmApplicant.limitAmt" /> <bean:message bundle="quotationApplicationResources" key = "quotation.newQuotation.InRs" /></div>
									<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
										<html:text property="approvedLimitAmount"  styleId="APPROVED_LIMIT_AMOUNT"  readonly="true"  style="width:130px; text-align: right" />  
									</div>
														
									<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><bean:message bundle="quotationApplicationResources" key = "quotation.dmApplicant.limitAvlblAmt" /> <bean:message bundle="quotationApplicationResources" key = "quotation.newQuotation.InRs" /></div>
									<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
										<html:text property="availableLimitAmount" styleId="AVAILABLE_LIMIT_AMOUNT"    readonly="true"   style="width:130px;text-align: right" />  
									</div>
														
									<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"><bean:message bundle="quotationApplicationResources" key = "quotation.newQuotation.diaBoardRepresentativeCode" /></div>
									<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
										<html:text property="groupeCode" styleId="GROUP_CODE"  readonly="true"  />  
									</div>	
								</div>
							 </logic:equal>
							 </div>
							 
							<!-- add end 1.0.0.20 -->
							
							<!-- add start 1.0.0.37 MLA Agreement Information -->
							<!-- Visible for asset categories listed in losConstants.properties key: los.creditDecision.mlaSection.assetCategoryIds
							     Currently: Equipment (1000000003). To enable for additional asset categories, append the ID to that config key. -->
							<fieldset ng-show="showMlaSection">
							<div class="col-lg-12 col-md-12 col-sm-12 col-xs-12" id="mlaSectionDiv">
								<div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.legend.MlaAgreementInfo" />
								</div>
								
								<!-- MLA Number: always auto-populated, always read-only -->
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.mlaNumber" /><span style="color:red;">*</span>
								</div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<html:text property="mlaNumber" styleId="mlaNumber" readonly="true" style="width:160px;" />
								</div>
								
								<!-- MLA Date: disable/enable controlled by losConstants.properties key los.creditDecision.mlaDate.editable -->
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.mlaDate" /><span style="color:red;">*</span>
								</div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<html:text property="mlaDate" styleId="mlaDate"
										style="width:160px;"
										ng-attr-readonly="{{!mlaDateEditable || userType!='MKT' ? 'readonly' : undefined}}" />
								</div>
								
								<!-- Fixed Pro-rata Amount: editable by MKT only -->
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.fixedProRataAmount" />
								</div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<html:text property="fixedProRataAmount" styleId="fixedProRataAmount"
										style="width:160px; text-align:right;"
										ng-attr-readonly="{{userType!='MKT' ? 'readonly' : undefined}}"
										onkeypress="return isValidNumber(event);" />
								</div>
								
								<!-- Interim Rent Amount: always auto-populated from inflow, always read-only -->
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.interimRentAmount" />
								</div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<html:text property="interimRentAmount" styleId="interimRentAmount"
										readonly="true" style="width:160px; text-align:right;" />
								</div>
								
								<!-- Special Conditions: editable by MKT only -->
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.specialConditions" />
								</div>
								<div class="col-lg-10 col-md-10 col-sm-9 col-xs-6">
									<html:textarea property="mlaSpecialConditions" styleId="mlaSpecialConditions"
										rows="3" cols="80"
										ng-attr-readonly="{{userType!='MKT' ? 'readonly' : undefined}}" />
								</div>
								
								<!-- Authorized Person (Lessee): editable by MKT only -->
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.authorizedPersonLessee" /><span style="color:red;">*</span>
								</div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<html:text property="authorizedPersonLessee" styleId="authorizedPersonLessee"
										style="width:160px;" maxlength="100"
										ng-attr-readonly="{{userType!='MKT' ? 'readonly' : undefined}}" />
								</div>
								
								<!-- Authorized Person (Lessor): editable by MKT only -->
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<bean:message bundle="losApplicationResource" key="los.creditDecision.authorizedPersonLessor" /><span style="color:red;">*</span>
								</div>
								<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6">
									<html:text property="authorizedPersonLessor" styleId="authorizedPersonLessor"
										style="width:160px;" maxlength="100"
										ng-attr-readonly="{{userType!='MKT' ? 'readonly' : undefined}}" />
								</div>
								
								<!-- hidden field to pass MLA record id on save -->
								<html:hidden property="mlaAgreementId" styleId="mlaAgreementId" />
							</div>
							</fieldset>
							<!-- add end 1.0.0.37 MLA Agreement Information -->
							
			  </div>
		</div>
	</div>
		</logic:equal>
		
	
	
	
	
		
		<!-- ravi start code for dm sanction end -->
			<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id = "dis6">
			
				<logic:notEmpty name="DesignData">
				<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
				<div class="legend col-lg-12 col-md-12 col-sm-12 col-xs-12"><bean:message bundle="losApplicationResource" key="los.creditDecision.CreditDecision" /></div>
			<table id="emiinfo" class="main_body" width="100%">
			<% 
			     sTempData =(String[][])request.getAttribute("DesignData");
			       
			   for( int l = 0; l <sTempData.length ; l++)
			{ 
			                strDdrcode  = sTempData[l][0].split(",");  // creditofficer dropdown code
						    strDdrValue = sTempData[l][1].split(","); // creditofficer dropdown value
					        remarks     = sTempData[l][6];            // creditofficer remark value
						    lineStatus  = sTempData[l][7];             // lineStatus that row enable mode or disable mode
						    DropDownSavedValue = sTempData[l][2];     // dropdown saved value
						     DropDownSavedCode = sTempData[l][10];     // dropdown saved value
						    RejectVal = sTempData[l][4].split(",");    // creditofficer reject dropdown value
					        Rejectcode = sTempData[l][3].split(",");   // creditofficer reject dropdown code
					        RejectCodeSavedValue = sTempData[l][5];    //  reject dropdown saved value
					        SNO    = sTempData[l][8];                  // Sno of table
					        DecisonDate = sTempData[l][9];             // for the Decision Date
					        lineLabel=sTempData[l][11];//1.0.0.13
			  //changes done by lalit garg for alignment on 13 dec 2011
			  
			   if(lineStatus.equalsIgnoreCase("D"))
			   {
			%> 
			                      <tr> <td width="1%"> </td>
			                         <!-- 1.0.0.0.7 --> <!-- 1.0.0.12 start-->
			                    <%if(session.getAttribute("entityId").toString().equalsIgnoreCase("1000000007"))// 1.0.0.10
			                      { %>
				                      <%if(SNO.equalsIgnoreCase("1"))// 1.0.0.10
				                      { %>
				                       <td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.creditDecision.actionByMkt" /></td>
				                       <%}else{ %>
							           <td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.creditDecision.actionByCr" /> <%=SNO%></td>
							           <%} %>
						          <%} 
						            
			                      else if(session.getAttribute("entityId").toString().equalsIgnoreCase("1000000008") )// 1.0.0.10
			                     	{ %>
						           <%-- <td width="10%" nowrap="nowrap">Approval Level <%=SNO%></td> --%><!-- 1.0.0.13 -->
						           <td width="10%" nowrap="nowrap"><%=lineLabel%></td><!-- 1.0.0.13 -->
						           <%}else{ %>
							           <td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.creditDecision.actionByCr" /> <%=SNO%></td>
							           <%} %>
						           <!-- 1.0.0.12 end-->
						          
						            <td width="10%">
										<select name='actionbycrofficer1' disabled="disabled"style='width:130px' ><option value='0'><bean:message bundle="losApplicationResource" key="los.common.select" /></option><%for(int w =0; w<strDdrValue.length ; w++){if(strDdrcode[w].equalsIgnoreCase(DropDownSavedValue)){%><option value= <%=strDdrcode[w]%> selected><%= strDdrValue[w] %></option> <%}else{%><option value= <%=strDdrcode[w]%>><%= strDdrValue[w] %></option> <%}}%></select>
							</td> 
									<td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.creditDecision.RejectCode" /></td>
										<td width="10%">
									    <select name='rejectcode1'disabled="disabled" style='width:140px'><option value='0'>SELECT</option><%for(int m=0; m<RejectVal.length ; m++){if(Rejectcode[m].equalsIgnoreCase(RejectCodeSavedValue)){%><option value= <%=Rejectcode[m]%> selected><%= RejectVal[m] %></option> <%}else{%><option value= <%=Rejectcode[m]%>><%= RejectVal[m] %></option> <%}}%></select>
										</td> <td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.creditDecision.decisionDateTime" /></td>
										
										<td width="10%">
											<input type= "text" value = '<%=DecisonDate %>' name= "Date1" id="Date1" disabled="disabled" maxlength= "8"  />
										</td>
										<%-- <logic:notEqual name="entityId" value="1000000008">
										<td >	<a href='#' style="text-decoration: none" onClick="cal19.select(document.forms[0].Date1,'Date1_link','dd-NNN-yyyy'); return false;"
										NAME="Date1_link" ID="Date1_link" title='Calendar' > <i class="fa fa-calendar" aria-hidden="true" ></i> </a>	
										</td> 
										</logic:notEqual> --%>
									<td width="1%"> </td>
										<td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.verification.remarks" /></td>
										<td width="39%" colspan="12">
										<textarea rows='2' cols='40' name='remark1' disabled="disabled" ><%=remarks%></textarea>
										
										</td></tr>
						<% 
						  }
			      else
			      {
						%>			
						<tr>  <td width="1%"> </td>
						<!--  1.0.0.13 start -->
						<%if(session.getAttribute("entityId").toString().equalsIgnoreCase("1000000008"))// 1.0.0.10
			                      { %>
			                      <td width="10%" nowrap="nowrap" ><%=lineLabel%></td>
			                      <%}else{ %>
			                       <td width="10%" nowrap="nowrap" ><bean:message bundle="losApplicationResource" key="los.creditDecision.initiation" /></td>
			                       <%} %>
						    <!-- 1.0.0.13 end  -->
							
							
								<td width="10%">
								<select name='actionbycrofficer' id = 'actionbycrofficer' style="width:130px;background-color:#ebf3ff;" onChange='dis();' >
								<option value='0' selected><bean:message bundle="losApplicationResource" key="los.common.select" /></option>
								<%for(int w=0; w<strDdrValue.length ; w++){if(strDdrcode[w].equalsIgnoreCase(DropDownSavedValue)){%><option value= <%=strDdrcode[w]%> selected="selected"><%= strDdrValue[w] %></option> <%}else{%><option value= <%=strDdrcode[w]%> ><%= strDdrValue[w] %></option> <%}}%>
								</select>
									</td>
									<td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.creditDecision.RejectCode" /></td>
									<td width="10%">
									<select name='rejectcode' id ='rejectcode' disabled style='width:140px'><option value='0'><bean:message bundle="losApplicationResource" key="los.common.select" /></option><%for(int m=0; m<RejectVal.length ; m++){%><option value= <%=Rejectcode[m]%>><%= RejectVal[m] %></option> <%}%></select>
									</td> <td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.creditDecision.decisionDateTime" /></td>
									
										<td width="10%">
										<input type= "text" value ='<%=DecisonDate %>'name= "Date" id="Date" maxlength= "11" disabled="disabled"  /><input type='hidden' id="sn" value= "<%=SNO%>">
										</td>
										<%-- <td><a href='#' style="text-decoration: none"
										onClick="cal19.select(document.forms[0].Date,'Date_link','dd-NNN-yyyy'); return false;"
										NAME="Date_link" ID="Date_link"
										title='Calendar'><i class="fa fa-calendar" aria-hidden="true" ></i> </a>
											
										</td> --%>
			<td width="1%">
										</td>
										<td width="10%" nowrap="nowrap"><bean:message bundle="losApplicationResource" key="los.breakDetail.remarks" /></td>
										
										<td width="39%" colspan="12">
											<textarea rows='2' cols='40' style="background-color:#ebf3ff;"  name='remark' id='remark'><%=remarks%></textarea>
											<input type="hidden" id="lineStatus" value="<%=lineStatus%>" ></input>
										</td></tr>
			<%
			  } 
			 }
			%>	
			
						
			<logic:equal name="entityId" value="1000000008">
			<tr>
			<td width="1%"></td>
			<td width="10%"><bean:message bundle="losApplicationResource" key="los.creditDecision.poTo" /></td>
			<td width="39%" colspan="3">
			  <!--  <input type="text" rows='2' cols='60' name='dm_mailPOTo' id='dm_mailPOTo' title="More than one E Mail IDs could be entered separated by comma."></input> -->
			<html:text property='dm_mailPOTo'  styleId='dm_mailPOTo' title="More than one E Mail IDs could be entered separated by comma."></html:text>
			</td>
			
			<td width="10%"><bean:message bundle="losApplicationResource" key="los.creditDecision.poCc" /></td>
			<td width="39%" colspan="5">
			<!-- <input type="text" rows='2' cols='60' name='dm_mailPOCC' id='dm_mailPOCC' title="More than one E Mail IDs could be entered separated by comma."></input> -->
			<html:text property='dm_mailPOCC'  styleId='dm_mailPOCC' title="More than one E Mail IDs could be entered separated by comma."></html:text>
			</td>
			
			</tr>	
			</logic:equal>	
			
			
			<!--------------------------------------------- nishant start for cam level cr 1.0.0.0.6---- 1.0.0.14 start----------------------------------->	
				<tr><td colspan="10" >
<html:hidden property="cam_camdtlID" styleId="temp_camdtlID"/>		
<html:hidden property="saveCamString" styleId="saveCamStringId"/>
<html:hidden property="assetCategoryId" />				
			
	<logic:equal name="entityId" value="1000000007">
		
			<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" id="camSectionDivId" style="display: none;">	
				<div class=" legend col-lg-12 col-md-12 col-sm-12 col-xs-12"><bean:message bundle="losApplicationResource" key="los.creditDecision.camReport" /> </div>
					
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" style="margin-top: -4px !important; margin-bottom: -4px !important;" >	
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.creditDecision.creditRating" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:text  property="cam_creditRating" style="background-color:#ebf3ff;" styleId="cam_creditRatingId"  />
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.homeloan.product" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:select property="cam_productId" styleId="temp_cam_productId" style="background-color:#ebf3ff;" onchange="getAssetCategory('Y')" disabled="true" >
									<html:option value="0"><bean:message bundle="losApplicationResource" key="los.common.select" /></html:option>
									<logic:notEmpty name="productCollection" >
											<html:options collection="productCollection" property="masterId" labelProperty="masterName" />
									</logic:notEmpty>
								</html:select>	
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.homeloan.assetcategory" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								 <html:select property="cam_AssetCatId" style="background-color:#ebf3ff;" styleId="temp_cam_AssetCatId" disabled="true">
										<html:option value="0"><bean:message bundle="losApplicationResource" key="los.common.select" /></html:option>
								</html:select>
							</div>
					</div>
					
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" style="margin-top: -4px !important; margin-bottom: -4px !important;" >	
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6 hoveryDiv">
												Door To Door Ma ...
												<span style="display:none;">
												Door To Door Maturity of Transaction(Months)
												</span>
											</div>
							
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:text  property="cam_maturityOfTrans" style="background-color:#ebf3ff; text-align:right;" styleId="cam_maturityOfTransId" onkeypress="return (event.charCode >= 48 && event.charCode <= 57 )" maxlength="2" />
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.creditDecision.corpGuarantee" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:select property="cam_coporateGuarantee"  style="background-color:#ebf3ff;" styleId="cam_coporateGuaranteeId"  >
									<html:option value="0"><bean:message bundle="losApplicationResource" key="los.common.select" /></html:option>
									<html:option value="Y"><bean:message bundle="losApplicationResource" key="los.personalInfo.Yes" /></html:option>
									<html:option value="N"><bean:message bundle="losApplicationResource" key="los.personalInfo.No" /></html:option>
								</html:select>
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.creditDecision.comfortLetterFromParent" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:select property="cam_CLfromParent"  style="background-color:#ebf3ff;" styleId="cam_CLfromParentId"  >
									<html:option value="0"><bean:message bundle="losApplicationResource" key="los.common.select" /></html:option>
									<html:option value="Y"><bean:message bundle="losApplicationResource" key="los.personalInfo.Yes" /></html:option>
									<html:option value="N"><bean:message bundle="losApplicationResource" key="los.personalInfo.No" /></html:option>
								</html:select>
							</div>
					</div>
					
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" style="margin-top: -4px !important; margin-bottom: -4px !important;" >	
					
						
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.creditDecision.mortgage" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:select property="cam_Mortgage"  style="background-color:#ebf3ff;" styleId="cam_MortgageId"  >
									<html:option value="0"><bean:message bundle="losApplicationResource" key="los.common.select" /></html:option>
									<html:option value="Y"><bean:message bundle="losApplicationResource" key="los.personalInfo.Yes" /></html:option>
									<html:option value="N"><bean:message bundle="losApplicationResource" key="los.personalInfo.No" /></html:option>
								</html:select>
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.disbursal.dm.securityDeposit" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:select property="cam_securityDeposite"  style="background-color:#ebf3ff;" styleId="cam_securityDepositeId"  >
									<html:option value="0"><bean:message bundle="losApplicationResource" key="los.common.select" /></html:option>
									<html:option value="Y"><bean:message bundle="losApplicationResource" key="los.personalInfo.Yes" /></html:option>
									<html:option value="N"><bean:message bundle="losApplicationResource" key="los.personalInfo.No" /></html:option>
								</html:select>
							</div>
					</div>
					<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" style="margin-top: -4px !important; margin-bottom: -4px !important;" >	
					
					      <div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.creditDecision.commentsRecommendations" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:textarea property="cam_recommandation"  style="background-color:#ebf3ff;height: 90px;overflow: auto !important;" styleId="cam_recommandationId" />
								
								
								
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.creditDecision.recommendSubjectTo" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								 <html:textarea  property="cam_recommandationTo" style="background-color:#ebf3ff;height: 90px;overflow: auto !important;" styleId="cam_recommandationToId"   onmouseover="setToolTipForLov(this);"/> 
							
								
							</div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" ><bean:message bundle="losApplicationResource" key="los.creditDecision.others" /></div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								
								<html:textarea  property="cam_others" style="background-color:#ebf3ff;height: 90px;overflow: auto !important;" styleId="cam_othersId"   onmouseover="setToolTipForLov(this);"/>
								
							</div>
					</div>
					
				<%-- 	<div class=" col-lg-4 col-md-4 col-sm-6 col-xs-12">
							<div class="col-lg-6 col-md-6 col-sm-12 col-xs-12"  style="margin-top: 5px" >Others</div>
							<div class="col-lg-6 col-md-6 col-sm-12 col-xs-12" >
								
								<html:textarea  property="cam_others" style="background-color:#ebf3ff;height: 90px;overflow: auto !important;" styleId="cam_othersId"   onmouseover="setToolTipForLov(this);"/>
								
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >Transaction Type</div>
													
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:select property="cam_transactionType" style="background-color:#ebf3ff;" styleId="cam_transactionTypeId"  >
									<html:option value="0">SELECT</html:option>
									<html:option value="STANDARD">STANDARD</html:option>
									<html:option value="NON-STANDARD">NON-STANDARD</html:option>
								</html:select>
							</div>
					</div> --%>
					
					
					<%-- <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" style="margin-top: -4px !important; margin-bottom: -4px !important;">	
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" >Comments/Recommendations</div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								<html:textarea property="cam_recommandation"  style="background-color:#ebf3ff;height: 90px;" styleId="cam_recommandationId" />
								
								
								
							</div>
							
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6"  style="margin-top: 5px" >Recommend Subject To</div>
							<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
								 <html:textarea  property="cam_recommandationTo" style="background-color:#ebf3ff;height: 90px;" styleId="cam_recommandationToId"   onmouseover="setToolTipForLov(this);"/> 
							
								
							</div>
					</div> --%>
					
			</div>		
	</logic:equal>	
	</td></tr>
<!--------------------------------------------- nishant end for cam level cr 1.0.0.0.6 ------------1.0.0.14 end--------------------------->	
			<tr>
										<td width="1%">
										<br></td>
										<!----------------- add by 1.0.0.25 ----------------------->	
										<td width="2%" colspan="3"><br></td>
										<td width="19%" align="right" colspan="2">
										<span>
										<html:select property="vendorId"  styleId="vendorId" style="width:130px;"   onchange="javascript:disabledGenLoi(this)"> <!-- add by 1.0.0.32 ---->
										<logic:notEmpty name="sdvendorCol">
												<html:options collection="sdvendorCol" 	property="ID" labelProperty="NAME" />
										</logic:notEmpty>
										</html:select>
										</span>
										</td>
										<td align="left" colspan="5">
										<!----------------- end by 1.0.0.25 ----------------------->
											<logic:notEqual name="entityId" value="1000000006"><logic:notEqual name="entityId" value="1000000007"><logic:notEqual name="entityId" value="1000000008">
											<input type ="button" name="CRReport1" id="CRReport1" disabled="disabled" class="btn btn-primary btn-sm" value="Credit Decision Letter" onclick="showMakerReport();"/>
											</logic:notEqual></logic:notEqual></logic:notEqual>
											
											
			
		
			</div>
			</logic:notEmpty>
		
				<%
				 } 
				%>
				
				
				<!-- 1.0.0.0.2 start -->
				<span id="sanctionId">
								<logic:notEqual name="entityId" value="1000000006"><logic:notEqual name="entityId" value="1000000007"><logic:notEqual name="entityId" value="1000000008"><!-- add by 1.0.0.25 -->
											
							<input type="button" class="btn btn-primary btn-sm" id="btnSanction" name="btnSanction" value="Sanction Letter"  onclick="javascript:printSanctionLetter()">
							<script type="text/javascript">
										if(document.forms[0].actionbycrofficer1)
										{
											if(document.forms[0].actionbycrofficer1[0])
											{
												if(document.forms[0].actionbycrofficer1[0].value!="0")
							   					{
							   					  document.getElementById("btnSanction").style.disabled=false;
												}
											}										
											else
											{
												if(document.forms[0].actionbycrofficer1.value!="0")
						   						{
						   						  document.getElementById("btnSanction").disabled=false;
												}
											}
										}
						   		</script>
						   		<!-- Changes By Apurva on 11th jan 2018 1.0.0.0.0  -->
						   		</logic:notEqual></logic:notEqual></logic:notEqual>
	</span>
	
<!--------------------------------------------- nishant start for cam level cr- 1.0.0.0.6-------------------------------------->	
	<span id="camId">
		<%-- <logic:notEqual name="entityId" value="1000000007">
			<input type="button" class="btn btn-primary btn-sm" id="btnCAM" name="btnCAM" value="CAM"  onclick="javascript:printCAM()">
		</logic:notEqual> --%><!-- commentted by nishant as lease cam report button is there 1.0.0.0.8 -->
							
		<logic:equal name="entityId" value="1000000007">
			<input type="button" class="btn btn-primary btn-sm" id="btnCAM" name="btnCAM" value="LEASE CAM"  onclick="javascript:printCAMforCustomerLimit()">
		</logic:equal>
	</span>
	
<!--------------------------------------------- nishant end for cam level cr 1.0.0.0.6 --------------------------------------->	
	
	
	
	<logic:equal name="entityId" value="1000000008">
	
    <input type="button" class="btn btn-primary btn-sm" id="btnLOI" name="btnLOI" ng-hide="asset_catagory !='1000000003'?true:false" ng-disabled="loi_disabled !='N' && userType !='MKT'" value="Generate LOI" ng-click="generateLoi()" > <!-- Add Button GenerateLOI for calling by 1.0.0.32  --> 
	<logic:equal name="ShowPo" value="Y">
		<span id="poId">
		
	<input type="button" class="btn btn-primary btn-sm" id="btnPO" name="btnPO" value="Generate PO Goods"  ng-click="generatePO()"> <!-- 1.0.0.26 --> <!-- Change generatePO button from Angular by 1.0.0.32  --> 
	<!-- 	<input type="button" class="btn btn-primary btn-sm" id="btnPOServices" name="btnPOServices" value="Generate PO Services"  onclick="javascript:generatePOServices()"> 1.0.0.26 1.0.0.27-->
	<input type="button" class="btn btn-primary btn-sm" id="btnEmail" name="btnEmail" value="EMAIL"  onclick="javascript:emailFunction()"> <!-- //  1.0.0.0.3 start  -->
	
			</span>
	
			</logic:equal>
			</logic:equal>
	<span id="dogenerationId">
	<!-- added by 1.0.0.25 --> 
	<input type="button" name="CreditOfficerHistory" id="CreditOfficerHistory" value="Credit History" class="btn btn-primary btn-sm" onclick="openHistory()"/>
	</span>
	<!--1.0.0.28 Start -->
	<logic:notEmpty name="crLimitDetails">
	<span id="qDEConfigurationBtn">
	<logic:iterate name ="crLimitDetails" id="itrListData" >
		<html:hidden name ="itrListData" property="partnerId" styleId="partnerId"  />
		<html:hidden name ="itrListData" property="partnerSchemeId" styleId="partnerSchemeId"  />
		<html:hidden name ="itrListData" property="qdeAppId"  styleId="qdeAppId" />	
	<input type="button" name="btnqDEConfig" id="qDEConfigurationId" value="View QDE Configuration" class="btn btn-primary btn-sm" onclick="return getConfigurationDetails()"/>
	</logic:iterate>
	</span>
	</logic:notEmpty>
	<!--1.0.0.28 End -->
	<span id="dogenerationId">
	<!-- end by 1.0.0.25 --> 		
						 <!-- added by ravi start --> 
						<logic:notEmpty name="CREDITDECISSIONSTATUS">
						    <logic:equal name="CREDITDECISSIONSTATUS" value="Y">
						    <script type="text/javascript">
						    </script>
							       <input class="btn btn-primary btn-sm" class="blueBotton" id="btnDoGeneration" name="btnDogeneration" value="DO GENERATION"  onclick="javascript:printDoGeneration()">
							</logic:equal>
							<logic:notEqual name="CREDITDECISSIONSTATUS" value="Y">
							       <input type="button" class="btn btn-primary btn-sm" id="btnDoGeneration" disabled="disabled"  name="btnDogeneration" value="DO GENERATION"  onclick="javascript:printDoGeneration()">
							</logic:notEqual>
					    </logic:notEmpty>
							
						 <!-- added by ravi end -->
	</span>
				
				
						</td>
			</tr>
</table>
				<!-- 1.0.0.0.2 end -->

	

					
</div>
		
</div>

</div>
	</div>
	</div>

</div>
</div>
</div>		
</html:form>

</body>
</html:html>
<%@include file="../common/screenFieldsXRules.jsp"%>
<%@include file="../common/screenFieldsXValidation.jsp"%>
<jsp:include page="../common/footer.jsp" />
<script src="vmenu/js/toggleMenu.js"></script>
<script src="js/bootstrap.min.js"></script>
<script src="js/slimscroll.js"></script>
<script>
$(document).ready(function(){
	if($("#sExpHL").css("display")=="none"){
		$(".sExpHLDiv").css("display","none");
	}
}); 

//Start 1.0.0.24
<logic:notEmpty name="staticInfoDtl">
	var dmStatusVal = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DM_STATUS;
	if(dmStatusVal != "PENDING"){
		if(document.getElementById("SaveLink") != null){document.getElementById("SaveLink").style.display="none";}
		if(document.getElementById("SaveExitLink") != null){document.getElementById("SaveExitLink").style.display="none";}
	}

</logic:notEmpty>
	//End 1.0.0.24
</script>
