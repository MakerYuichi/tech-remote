<!--  File NAME 	: dmPdeRcInsurance.jsp
+  PURPOSE		: RC, RM and Insurance details screen under DM PDE
+  CREATED BY	: Devin
+  CREATION DATE	: 29-Dec-2026
+  INITIAL VERSION : 1.0.0
+  **********************************************************************************************************************************
+  VERSION NO   UPDATED BY       UPDATED ON      REASON FOR CHANGE
+  1.0.0.1		Sanchi Agarwal	 29-Dec-2026	 RC, RM and Insurance tab UI
+  **********************************************************************************************************************************
 -->
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"    pageEncoding="ISO-8859-1" isELIgnored="false" %>
<%@page import="java.util.Date"%>
<%@ include file="../include/includeTld.inc"%> 
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="sform"%>
<!DOCTYPE HTML>
<html:html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge" />
	<title>miFIN</title>	
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
	<META HTTP-EQUIV="Cache-Control" CONTENT="no-cache">
	<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
	<META HTTP-EQUIV="Expires" CONTENT="0">
	<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
	<link href="css/newlos.css" rel="stylesheet" type="text/css">
	<link href="css/font-awesome.css" rel="stylesheet">
	<link href="css/responsive.css" rel="stylesheet">
	<link href="css/newCSM.css" rel="stylesheet">	
	<link href="css/font-awesome.css" rel="stylesheet">
<script type="text/javascript" src="js/validation.js"></script>
	<script type="text/javascript" src="js/jquery.js"></script>
	<script type="text/javascript" src="js/checkSessionAvailability.js"></script>
	<script type="text/javascript" src="js/genericValidationlos.js"></script>
	<script type="text/javascript" src="js/CalendarPopup.js"></script>
	<script type="text/javascript" src="js/PopupWindow.js"></script>
	<script type="text/javascript" src="js/date.js"></script>
	<script type="text/javascript" src="js/json2.js"></script>	
	<script type="text/javascript" src="js/AnchorPosition.js"></script>
	<script type="text/javascript" src="js/angular.min.js"></script>
	<script src="js/controller/dmPdeRcInsurance_controller.js"></script>
	<script type="text/javascript">document.write(getCalendarStyles());</script>
	
	<%@ page import="qc.llmhome.dto.PaginationDTO"%>
	
	<script type="text/javascript" ID="js19">
	var cal19 = new CalendarPopup();
	cal19.showYearNavigation();
	cal19.showYearNavigationInput();
</script>
<script type="text/javascript">

var mastersListobj = '${mastersListGson}';
mastersListobj = mastersListobj ? JSON.parse(mastersListobj) : {};

var dmPdeRcInsObj = '${dmPdeRcInsDtlsStr}';
dmPdeRcInsObj = dmPdeRcInsObj ? JSON.parse(dmPdeRcInsObj) : {};
dmPdeRcInsObj = dmPdeRcInsObj || {};

var temp_screenId='${param.screenId}';	
var temp_mode= '${param.mode}';
var temp_screenName= '${param.screenName}';

var screenDisabledsaveFlag = false;
var pdeAppEnableFlag = 'Y';
var authMode='<bean:write name ="activityInfo" property="activityMode"/>';
// RC section auto-populated fields from static info (getstaticinfo)
var staticModelName='<bean:write name="StaticInfo" property="modelName"/>';
var staticEngineNo='<bean:write name="StaticInfo" property="engineNo"/>';
var staticChassisNo='<bean:write name="StaticInfo" property="chassisNo"/>';
// document upload/download - 1.0.0.11
var temp_dmId='<bean:write name="prospectListInfo" property="loanDetailProspectId"/>';
var entityIdVal='<%=session.getAttribute("entityId")%>';
<%if(request.getParameter("action")!=null){%>
		   var actionName='<%=request.getParameter("action")%>';
		   if(actionName=="view")
		      { screenDisabledsaveFlag=true;}
		<%}%> 

</script>

</head>
<body   id="dmPdeRcInsBodyId"  ng-app="dmPdeRcInsApp" ng-controller="dmPdeRcInsCtrl" >
<%@include file="../common/header.jsp"%>
 <%@include file="../quotation/quotationHeader.jsp"%> 
	
<jsp:include page="../los/menu.jsp" flush="false" /> 

<logic:notEmpty name ="StaticInfo">
		<jsp:include page="../common/staticinfo.jsp" flush="false"/>
</logic:notEmpty>
	
		
<div   id="vetiTd" ><%@ include file="../vmenu/menu.jsp" %>	</div>
<div  class="toggling">	<%@ include file="../vmenu/vmenuTgl.jsp" %>	</div>

<sform:form method="get" action="save">

<!---------------------------------------------------- div container-fluid start   --------------------------------------------->		
<div class="container-fluid" >	
	
 	<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12" >
 	<!---------------------------------------------------- fieldset1 start   --------------------------------------------->
 		<fieldset ng-disabled="screenDisabledsaveFlag">	
 		<fieldset ng-disabled="ENABLE_FLAG == 'Y'?false:true"> 			
		<div class="legend  col-lg-12 col-md-12 col-sm-12 col-xs-12" style="line-height: 22px"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.screenTitle"/>
			<input type="button"  style="float:right" value="SEND TO AUTHOR" ng-click="save('S')" class="btn btn-primary btn-sm" ng-show="authMode =='M'?true:false">
			
		</div>
		
		<!-- ============ SECTION A : RC DETAILS ============ -->
		<div class="legend  col-lg-12 col-md-12 col-sm-12 col-xs-12" style="line-height: 22px"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.rcDetails"/></div>
		<div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12">
			
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.rcStatus"/></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
				<select id="RC_STATUS" ng-model="rcDetails.RC_STATUS" style="background-color:#ebf3ff;" > 
					<option value=""><bean:message bundle="losApplicationResource" key="los.common.select" /></option>
					<option ng-repeat="value in rcStatusList" value="{{value.id}}">{{value.name}}</option>
				</select>
			</div>
			
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="quotationApplicationResources" key="quotation.asset.model"/></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
				<input type="text" id="MODEL"  ng-model="rcDetails.MODEL" ng-disabled="true" style="background-color:#ebf3ff;" title="{{rcDetails.MODEL}}"/>
			</div>
			
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="quotationApplicationResources" key="quotation.asset.engineNo"/></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
				<input type="text" id="ENGINE_NO"  ng-model="rcDetails.ENGINE_NO" ng-disabled="true" style="background-color:#ebf3ff;" title="{{rcDetails.ENGINE_NO}}"/>
			</div>
			
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="quotationApplicationResources" key="quotation.asset.chassisNo"/></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
				<input type="text" id="CHASSIS_NO"  ng-model="rcDetails.CHASSIS_NO" ng-disabled="true" style="background-color:#ebf3ff;" title="{{rcDetails.CHASSIS_NO}}"/>
			</div>
			
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.hpDetails"/></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
				<input type="text" id="HP_DETAILS"  ng-model="rcDetails.HP_DETAILS" maxlength="100" title="{{rcDetails.HP_DETAILS}}" />
			</div>
			
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.rmVisit"/></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
				<select id="RM_VISIT" ng-model="rcDetails.RM_VISIT" style="background-color:#ebf3ff;" > 
					<option value=""><bean:message bundle="losApplicationResource" key="los.common.select" /></option>
					<option ng-repeat="value in yesNoList" value="{{value.id}}">{{value.name}}</option>
				</select>
			</div>
			
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" ><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.rcCopy"/></div>
			<div class="col-lg-2 col-md-2 col-sm-3 col-xs-6" >
				<!-- 1.0.0.11 Document upload on SAVE / download via ObjectViewServlet -->
				<input type="file" id="RC_COPY_FILE" style="width:100%;" />
				<div style="margin-top:5px;">
					<input type="button" value="UPLOAD" class="btn btn-primary btn-sm" ng-click="selectRcCopyFile()" style="margin-right:5px;" />
					<input type="button" value="DOWNLOAD" class="btn btn-primary btn-sm" ng-click="downloadRcCopy()" />
				</div>
			</div>
		</div>
		
		<!-- ============ SECTION B : INSURANCE DETAILS ============ -->
		<div class="legend  col-lg-12 col-md-12 col-sm-12 col-xs-12" style="line-height: 22px"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.insuranceDetails"/>
			<input type="button" value="REMOVE" ng-click="removeInsuranceDetail()"  style="float:right;margin-right:5px;" class="btn btn-primary btn-sm" > 
			<input type="button" value="ADD" id = "insuranceAdd" ng-click="addInsuranceDetail()"  style="float:right;margin-right:5px;" class="btn btn-primary btn-sm">
		</div>
		<div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
			<div class="col-lg-12 col-md-12 col-sm-12 col-xs-12" name="scrolltable" style="height: 250px; overflow: auto;">
				<table style="width: 100% !important;">
					<tr valign="top" class="list_header">
						<td style="padding:4px;width:3%;white-space:nowrap;"></td>
						<td style="padding:4px;width:9%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.insuranceType"/></td>
						<td style="padding:4px;width:9%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.insuranceFunded"/></td>
						<td style="padding:4px;width:15%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.insuranceCompany"/></td>
						<td style="padding:4px;width:6%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.year"/></td>
						<td style="padding:4px;width:12%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.policyNo"/></td>
						<td style="padding:4px;width:10%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.insuranceAmount"/></td>
						<td style="padding:4px;width:11%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.startDate"/></td>
						<td style="padding:4px;width:11%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.endDate"/></td>
						<td style="padding:4px;width:14%;white-space:nowrap;"><bean:message bundle="lmsApplicationResource" key="lms.dmPdeRcIns.policyDocument"/></td>
					</tr>

					<tr ng-repeat="itr_insObj in insuranceList">
					   <td style="padding:4px;text-align:center;"><input type="checkbox" ng-model="itr_insObj.SELECT" /></td>
					   <td style="padding:4px;">
						   <select id="INSURANCE_TYPE{{$index}}" ng-model="itr_insObj.INSURANCE_TYPE" style="background-color:#ebf3ff;">
								<option value=""><bean:message bundle="losApplicationResource" key="los.common.select" /></option>
								<option ng-repeat="value in insuranceTypeList" value="{{value.id}}">{{value.name}}</option>
							</select>
					   </td>
					   <td style="padding:4px;">
						   <select id="INSURANCE_FUNDED{{$index}}" ng-model="itr_insObj.INSURANCE_FUNDED" style="background-color:#ebf3ff;">
								<option value=""><bean:message bundle="losApplicationResource" key="los.common.select" /></option>
								<option ng-repeat="value in yesNoList" value="{{value.id}}">{{value.name}}</option>
							</select>
					   </td>
					   <td style="padding:4px;"><input type="text" id="INSURANCE_COMPANY{{$index}}" ng-model="itr_insObj.INSURANCE_COMPANY" maxlength="100" title="{{itr_insObj.INSURANCE_COMPANY}}"/></td>
					   <td style="padding:4px;"><input type="text" id="YEAR_NO{{$index}}" ng-model="itr_insObj.YEAR_NO" maxlength="4" style="width:60px;" title="{{itr_insObj.YEAR_NO}}" onkeypress="return ((event.keyCode>47 && event.keyCode<58))"/></td>
					   <td style="padding:4px;"><input type="text" id="INSURANCE_POLICY_NO{{$index}}" ng-model="itr_insObj.INSURANCE_POLICY_NO" maxlength="50" title="{{itr_insObj.INSURANCE_POLICY_NO}}"/></td>
					   <td style="padding:4px;"><input type="text" id="INSURANCE_AMOUNT{{$index}}" ng-model="itr_insObj.INSURANCE_AMOUNT" title="{{itr_insObj.INSURANCE_AMOUNT}}" onkeypress="return ( (event.charCode >= 48 && event.charCode <= 57) || event.charCode == 46 )"/></td>
					   <td style="padding:4px;">
						   <input type="text" id="INSURANCE_START_DATE{{$index}}" ng-model="itr_insObj.INSURANCE_START_DATE" maxlength="20" title="{{itr_insObj.INSURANCE_START_DATE}}" onblur="javascript:checkDateFormat(this,'INSURANCE START DATE');" placeholder="DD-MON-YYYY" />
						   <a href='#' style="text-decoration: none" ng-click="getDateCalender('INSURANCE_START_DATE',$index)"
						   NAME="INSURANCE_START_DATE_link" ID="INSURANCE_START_DATE_link" title='Calendar' style="text-decoration: none"> <i class="fa fa-calendar" aria-hidden="true" style="margin-top: 6px;" ></i>
						   </a>
					   </td>
					   <td style="padding:4px;">
						   <input type="text" id="INSURANCE_END_DATE{{$index}}" ng-model="itr_insObj.INSURANCE_END_DATE" maxlength="20" title="{{itr_insObj.INSURANCE_END_DATE}}" onblur="javascript:checkDateFormat(this,'INSURANCE END DATE');" placeholder="DD-MON-YYYY" />
						   <a href='#' style="text-decoration: none" ng-click="getDateCalender('INSURANCE_END_DATE',$index)"
						   NAME="INSURANCE_END_DATE_link" ID="INSURANCE_END_DATE_link" title='Calendar' style="text-decoration: none"> <i class="fa fa-calendar" aria-hidden="true" style="margin-top: 6px;" ></i>
						   </a>
					   </td>
					   <td style="padding:4px;">
						   <!-- 1.0.0.11 Document upload on SAVE / download via ObjectViewServlet -->
						   <input type="file" id="INS_FILE{{$index}}" style="display:none;" />
						   <input type="button" value="UPLOAD" class="btn btn-primary btn-sm" ng-click="selectInsFile($index)" style="margin-right:3px;" />
						   <input type="button" value="DOWNLOAD" class="btn btn-primary btn-sm" ng-click="downloadInsFile(itr_insObj.INSURANCE_DTL_ID)" />
					   </td>
					</tr>
				</table>
			</div>
		</div>
		
		<logic:equal name ="activityInfo" property="activityMode" value="A">
			 <fieldset ng-disabled="pdeAppEnableFlag == 'N'?false:true"> 
			     <div class="col-lg-12 col-md-12 col-sm-12 col-xs-12">
					     <div class=" col-lg-12 col-md-12 col-sm-12 col-xs-12 legend">
							<bean:message bundle="lmsApplicationResource" key = "lms.authorRemark.authorComments"/>
						</div>
						<div class="col-xs-12 col-sm-6 col-md-6 col-lg-7" style="height:24px;">
							<logic:equal name ="activityInfo" property="activityMode" value="A"> <bean:message bundle="lmsApplicationResource" key = "lms.authorRemark.approvalDecision"/></logic:equal>
							
							
						<input type="radio" ng-model="arApprove" ng-click="setValue('A');" ng-value="A" ng-checked="arApprove == 'A'?true:false" name ="appDecision">
					
						<bean:message bundle="lmsApplicationResource" key = "lms.authorRemark.approve"/> 
					
						<input type="radio" ng-model="arApprove" ng-value="R" ng-click="setValue('R');"  ng-checked="arApprove == 'R'?true:false" name ="appDecision">
						<bean:message bundle="lmsApplicationResource" key = "lms.authorRemark.reject"/>
						
						</div>
						
							<div class="col-xs-12 col-sm-6 col-md-6 col-lg-5">
							<div class="col-xs-12 col-sm-4 col-md-4 col-lg-4" >
								<bean:message bundle="lmsApplicationResource" key = "lms.authorRemark.remarks"/>
							</div>
							<div class="col-xs-12 col-sm-8 col-md-8 col-lg-8" >
								<input type="text" style="background-color:#ebf3ff;" id="AUTHOR_REMARKS_ID" ng-model="AUTH_REMARKS" rows="3" cols="45"   />
							</div>
						</div>	
		    
		   			 </div>	
	   		</fieldset>
	   		</logic:equal>
		</fieldset>	
			
			
		<!---------------------------------------------------- fieldset1 end   --------------------------------------------->
	</div>
</div>	
<!---------------------------------------------------- div container-fluid end   --------------------------------------------->	
</sform:form>
							
<%@ include file="../common/footer.jsp"%>

</body>
</html:html>

<script src="vmenu/js/toggleMenu.js"></script>
<script src="js/bootstrap.min.js"></script>
<script src="js/slimscroll.js"></script>
