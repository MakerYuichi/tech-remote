/*+  File NAME 	: dmPdeRcInsurance_controller.js
+  PURPOSE		: RC, RM and Insurance details screen under DM PDE
+  CREATED BY	: Devin
+  CREATION DATE	: 29-Dec-2026
+  INITIAL VERSION : 1.0.0.0
+  **********************************************************************************************************************************
+  VERSION NO   UPDATED BY       UPDATED ON      REASON FOR CHANGE
+  1.0.0.1		Sanchi Agarwal			31-Dec-2026		 RC, RM and Insurance tab UI - dropdown master codes, first-year insurance auto-population, document upload/download on SAVE, checkbox row select with soft-delete
+**********************************************************************************************************************************
*/

var app = angular.module('dmPdeRcInsApp', []);

app.$inject = ['$scope'];
app.directive('format', ['$filter', function ($filter) {
    return {
        require: '?ngModel',
        link: function (scope, elem, attrs, ctrl) {
            if (!ctrl) return;

            ctrl.$formatters.unshift(function (a) {
                return $filter(attrs.format)(ctrl.$modelValue,"");
            });

            ctrl.$parsers.push(function(val) {
                if (angular.isUndefined(val)) {
                    var val = '';
                }
                var clean = val.replace(/[^0-9\.]/g, '');
                var decimalCheck = clean.split('.');

                if(decimalCheck.length > 2) {
                    decimalCheck[2] = decimalCheck[2].slice(0,2);

                    if(decimalCheck[2].substring(decimalCheck[2].length-1,decimalCheck[2].length) == "" || decimalCheck[2].substring(decimalCheck[2].length-2,decimalCheck[2].length-1) == "")
                    	{
                    	clean = decimalCheck[0]+ '.' + decimalCheck[1]  + decimalCheck[2];
                    	}
                    else
                    	{
                    	clean = decimalCheck[0] + decimalCheck[1] + '.' + decimalCheck[2];
                    	}
                }
                else if(decimalCheck.length == 2){
                    decimalCheck[1] = decimalCheck[1].slice(0,2);
                    clean =decimalCheck[0] + '.' + decimalCheck[1];
                }
                else
                	{
                	clean =decimalCheck[0];
                	}

                if (val !== clean) {
                	ctrl.$setViewValue(clean);
                	ctrl.$render();
                }
                return clean;
              });

            elem.bind('blur', function(event) {
                var plainNumber = elem.val().replace(/[^\d|\-|\.+]/g, '');
                elem.val($filter(attrs.format)(plainNumber, ""));
            });
        }
    };
}]);

app.controller('dmPdeRcInsCtrl', function($scope, $http,$filter, $window,$rootScope) {

	var responseFlag = "Y";
	$scope.screenDisabledsaveFlag = screenDisabledsaveFlag;
	$scope.tempScreenId = temp_screenId;
	var authStatus = "A";
	$scope.authMode = authMode;
	$scope.pdeAppEnableFlag = pdeAppEnableFlag;
	$scope.temp_dmId = temp_dmId;
	$scope.entityIdVal = entityIdVal;

	// Fixed dropdown values as per specification
	// option.id is the code stored in DB (NUMBER/CHAR columns), option.name is the label
	$scope.rcStatusList = [{id:"1000000001",name:"Received"},{id:"1000000002",name:"Pending"}];
	$scope.yesNoList = [{id:"Y",name:"Yes"},{id:"N",name:"No"}];
	$scope.insuranceTypeList = [{id:"1000000001",name:"Fire"},{id:"1000000002",name:"Burglary"},{id:"1000000003",name:"Vehicle"}];

	// RC details section - columns as per PCUR_RC_DTL
	$scope.rcDetails = {
		RC_DTL_ID : "",
		RC_STATUS : "",
		MODEL : "",
		ENGINE_NO : "",
		CHASSIS_NO : "",
		HP_DETAILS : "",
		RM_VISIT : "",
		ACTIVE : "A"
	};

	// Insurance details grid
	$scope.insuranceList = [];
	// rows removed in UI but already saved in DB; sent back with ACTIVE='I' so proc soft-deletes them
	$scope.deletedInsuranceRows = [];

	$scope.AUTH_REMARKS  = !angular.isUndefined(dmPdeRcInsObj.authRemarks)?dmPdeRcInsObj.authRemarks:"";
	$scope.ENABLE_FLAG  = !angular.isUndefined(dmPdeRcInsObj.enableFlag)?dmPdeRcInsObj.enableFlag:"Y";
	$scope.arApprove  = !angular.isUndefined(dmPdeRcInsObj.authStatus)?dmPdeRcInsObj.authStatus:"A";

	var toArray = function(val)
	{
		if(angular.isArray(val))
		{
			return val;
		}
		return (val!=undefined && val!=null && val!="")?[val]:[];
	};

	var rcRows = toArray(dmPdeRcInsObj.P_CUR_RC_DTLS);
	if(rcRows.length>0)
	{
		var rcObj = rcRows[0];
		$scope.rcDetails.RC_DTL_ID = !angular.isUndefined(rcObj.RC_DTL_ID)?rcObj.RC_DTL_ID:"";
		$scope.rcDetails.RC_STATUS = !angular.isUndefined(rcObj.RC_STATUS) && rcObj.RC_STATUS!="" ? String(rcObj.RC_STATUS) : "";
		$scope.rcDetails.MODEL = !angular.isUndefined(rcObj.MODEL) && rcObj.MODEL!="" ? rcObj.MODEL : staticModelName;
		$scope.rcDetails.ENGINE_NO = !angular.isUndefined(rcObj.ENGINE_NO) && rcObj.ENGINE_NO!="" ? rcObj.ENGINE_NO : staticEngineNo;
		$scope.rcDetails.CHASSIS_NO = !angular.isUndefined(rcObj.CHASSIS_NO) && rcObj.CHASSIS_NO!="" ? rcObj.CHASSIS_NO : staticChassisNo;
		$scope.rcDetails.HP_DETAILS = !angular.isUndefined(rcObj.HP_DETAILS)?rcObj.HP_DETAILS:"";
		$scope.rcDetails.RM_VISIT = !angular.isUndefined(rcObj.RM_VISIT)?rcObj.RM_VISIT:"";
		$scope.rcDetails.ACTIVE = !angular.isUndefined(rcObj.ACTIVE)?rcObj.ACTIVE:"Y";
	}
	// fallback to static info when RC row absent or fields empty
	if(!$scope.rcDetails.MODEL){ $scope.rcDetails.MODEL = staticModelName; }
	if(!$scope.rcDetails.ENGINE_NO){ $scope.rcDetails.ENGINE_NO = staticEngineNo; }
	if(!$scope.rcDetails.CHASSIS_NO){ $scope.rcDetails.CHASSIS_NO = staticChassisNo; }

	$scope.insuranceList = toArray(dmPdeRcInsObj.P_CUR_INS_DTLS);
	// master IDs come back as numbers; select options are strings
	for(var insIdx=0; insIdx<$scope.insuranceList.length; insIdx++)
	{
		if($scope.insuranceList[insIdx].INSURANCE_TYPE!=undefined && $scope.insuranceList[insIdx].INSURANCE_TYPE!="")
		{
			$scope.insuranceList[insIdx].INSURANCE_TYPE = String($scope.insuranceList[insIdx].INSURANCE_TYPE);
		}
	}

	// First year insurance row auto-population on capitalisation is
	// handled by backend (row comes pre-populated in P_CUR_INS_DTLS)

	if(dmPdeRcInsObj.authStatus == "P")
		{
		$scope.arApprove = "A";
		}
	if(screenDisabledsaveFlag==true) 
	 {
		document.getElementById("saveID").style.display = "none";
		document.getElementById("saveExitID").style.display = "none";
	 }

	$scope.getDateCalender =function(fieldName,pos)
	 {
	   cal19.select(document.getElementById(fieldName+pos),fieldName+"_link~dmPdeRcInsBodyId~"+fieldName+"~insuranceList~"+pos,"dd-NNN-yyyy"); 
	    return false;
	 };

	$scope.addInsuranceDetail = function()
	{
		$scope.insuranceList.push({
			INSURANCE_DTL_ID : "",
			INSURANCE_TYPE : "",
			INSURANCE_FUNDED : "",
			INSURANCE_COMPANY : "",
			YEAR_NO : "",
			INSURANCE_POLICY_NO : "",
			INSURANCE_AMOUNT : "",
			INSURANCE_START_DATE : "",
			INSURANCE_END_DATE : "",
			ACTIVE : "A"
		});
	};

	// remove only checkbox-selected rows; persisted rows are soft-deleted (ACTIVE='I') via save string
	$scope.removeInsuranceDetail = function()
	{
		var removed = false;
		for(var i=$scope.insuranceList.length-1; i>=0; i--)
		{
			if($scope.insuranceList[i].SELECT == true || $scope.insuranceList[i].SELECT == "true")
			{
				var row = $scope.insuranceList[i];
				if(row.INSURANCE_DTL_ID!=undefined && row.INSURANCE_DTL_ID!=null && row.INSURANCE_DTL_ID!="")
				{
					row.ACTIVE = "I";
					$scope.deletedInsuranceRows.push(row);
				}
				$scope.insuranceList.splice(i,1);
				removed = true;
			}
		}
		if(!removed)
		{
			alert(("SELECT ROWS TO REMOVE.").toUpperCase());
		}
	};

	// file picker triggers; actual upload happens on SAVE
	$scope.selectRcCopyFile = function()
	{
		document.getElementById("RC_COPY_FILE").click();
	};

	$scope.selectInsFile = function(index)
	{
		document.getElementById("INS_FILE"+index).click();
	};

	// download via ObjectViewServlet, same button style as UPLOAD
	$scope.downloadRcCopy = function()
	{
		window.open("ObjectViewServlet?type=1200000102&ObjectID="+$scope.temp_dmId+"&entityId="+$scope.entityIdVal,"_blank");
	};

	$scope.downloadInsFile = function(insuranceDtlId)
	{
		if(!insuranceDtlId){ return; }
		window.open("ObjectViewServlet?type=1200000103&ObjectID="+insuranceDtlId+"&entityId="+$scope.entityIdVal,"_blank");
	};

	$scope.removeCommaOfVariable = function(objValue)
	 {
	 try{
	 	if(objValue!="" && objValue!=0 && objValue!=undefined)  
	 	{
	 	objValue = objValue.replace(/,/g, "");
	 	}
	 }
	 catch(err)
	 {}
	 	return objValue;
	 }

	$scope.getSaveString = function(keyString,objName)
	 {
	 	var screenKeyStringArray=keyString.split("~");
	 		var screenSaveString="";
	 		
	 		var screenSaveStringWithKey="";
	 		var value;
	 		var validationMsg="";
	 		
	 		var key;
	 		var lebalName;
	 		if($scope[objName].length==undefined || $scope[objName].length == 0)
	 		{
	 			for(var i=0; i<screenKeyStringArray.length; i++)
	 			{   
	 				value="" ; var validationKey="";   
	 	      		var singleKeyString=screenKeyStringArray[i] ;
	 	      		var keyArray=singleKeyString.split(":");
	 	      		key=keyArray[0];
	 	      		if(keyArray.length==2)
	 	      		{
	 	      			validationKey=keyArray[1];	     			
	 	      		}
	 	      		
	 	      		if( $scope[objName][key ]!=undefined)
	 			{	 					
	 					value=$scope[objName][key].replace (/,/g, "");
	 					value=value.trim();	
	 					if(validationKey!="")
	 					{
	 						lebalName=key.split("_").join(" ");
	 						if(!document.getElementById(key).disabled)
  						{
  						validate(document.getElementById(key),validationKey,lebalName);	
  						}						
	 					}
	 				}	
	 	      		value=$scope.removeCommaOfVariable(value);	
	 				screenSaveString+=value+"~";
	 			}
	 			screenSaveString+="^";
	 		}
	 		else
	 		{
	 			for(var j=0; j<$scope[objName].length; j++)
	 			{
	 				for(var i=0; i<screenKeyStringArray.length; i++)
	 				{   
	 				value="" ; var validationKey="";    
	 	     		var singleKeyString=screenKeyStringArray[i] ;
	 	     		var keyArray=singleKeyString.split(":");
	 	     		key=keyArray[0];
	 	     		if(keyArray.length==2)
	 	     		{
	 	     			validationKey=keyArray[1];	     			
	 	     		}
	 	     		else
	 	     		{validationKey="";}
	 	     		
	 	     		if( $scope[objName][j][key ]!=undefined)
	 	     		{
				 value=$scope[objName][j][key ];	
				 if( validationKey!=undefined && validationKey!="" )
					{
						lebalName=key.split("_").join(" ");
						if(!document.getElementById(key).disabled)
  						{
  						validate(document.getElementById(key),validationKey,lebalName);	
  						}						
	 					}	
	 				}
	 	     		value=$scope.removeCommaOfVariable(value);	
	 			screenSaveString+=value+"~";
	 				}
	 				screenSaveString = screenSaveString.substring(0, screenSaveString.length-1);
	 				screenSaveString+="^";
	 			}
	 		
	 		
	 		}
	 		
	 		screenSaveString=screenSaveString.substring(0,screenSaveString.length-1);
	 		
	 		return screenSaveString;
	 };

	$scope.save= function(saveType)
	 {
		if(responseFlag=="Y")
		{
		   responseFlag = "N";
		   $scope.saveData(saveType);
	     }
	   else
		{
		  alert(("Already in Process...").toUpperCase());
		  return;
		}

	 };

	$scope.saveData = function(saveType)   
	 {
		 tempData.errorMessages = "Errors:";
		  error="";
		 var rc_dtls="RC_DTL_ID~RC_STATUS~MODEL~ENGINE_NO~CHASSIS_NO~HP_DETAILS~RM_VISIT~ACTIVE";
		 var ins_dtls="INSURANCE_DTL_ID~INSURANCE_TYPE~INSURANCE_FUNDED~INSURANCE_COMPANY~YEAR_NO~INSURANCE_POLICY_NO~INSURANCE_AMOUNT~INSURANCE_START_DATE~INSURANCE_END_DATE~ACTIVE";
		 var rcSaveStr=$scope.getSaveString(rc_dtls, "rcDetails");
		 rcSaveStr = rcSaveStr.substring(0,rcSaveStr.length-1);
		 // empty grid must not send a blank record; removed rows go back with ACTIVE='I'
		 var insSaveStr="";
		 if($scope.insuranceList.length>0)
		 {
			 insSaveStr=$scope.getSaveString(ins_dtls, "insuranceList");
			 insSaveStr = insSaveStr.substring(0,insSaveStr.length-1);
		 }
		 if($scope.deletedInsuranceRows.length>0)
		 {
			 var delInsStr=$scope.getSaveString(ins_dtls, "deletedInsuranceRows");
			 delInsStr = delInsStr.substring(0,delInsStr.length-1);
			 insSaveStr = (insSaveStr=="" ? delInsStr : insSaveStr + "^" + delInsStr);
		 }
		 if($scope.authMode == "A")
			 {
			  
			  if($scope.AUTH_REMARKS  == "")
				  {
				  tempData.errorMessages = tempData.errorMessages + "\nAUTHOR REMARKS IS MANDATORY."
				  }
			 }
		 
		  
		    if (tempData.errorMessages != "Errors:") {
				alert((tempData.errorMessages).replace("Errors:",
						"").toUpperCase());
				responseFlag = "Y";
				return;
			}
		   else
		   {  
			   
			   
				var bool = confirm(("Proceeding to save changes.").toUpperCase());
			    if(!bool)
			    {
			    	responseFlag = "Y";  
			    	return;
			    }	    
			    else
			    {	
			    	
						
						// multipart save so document files ride along
					var formData = new FormData();
					formData.append("RC_SAVE_STR", rcSaveStr);
					if(insSaveStr!="")
					{
						formData.append("INS_SAVE_STR", insSaveStr);
					}
					formData.append("authRemarks", $scope.AUTH_REMARKS);
					formData.append("authStatus", authStatus);
					formData.append("screenId", $scope.tempScreenId);
					var rcFileInput = document.getElementById("RC_COPY_FILE");
					if(rcFileInput && rcFileInput.files && rcFileInput.files.length>0)
					{
						formData.append("RC_COPY_FILE", rcFileInput.files[0]);
					}
					for(var f=0; f<$scope.insuranceList.length; f++)
					{
						formData.append("INS_DTL_ID_"+f, $scope.insuranceList[f].INSURANCE_DTL_ID ? $scope.insuranceList[f].INSURANCE_DTL_ID : "");
						var insFileInput = document.getElementById("INS_FILE"+f);
						if(insFileInput && insFileInput.files && insFileInput.files.length>0)
						{
							formData.append("INS_FILE_"+f, insFileInput.files[0]);
						}
					}
					$.ajax({
				  		 url: "saveRcRmInsuranceDetail.sprg?isAjaxCalling=Y",
				  		 type: "post",
				  		 data: formData,
		  		 processData: false,
		  		 contentType: false,
		  		 ontext: document.body,
				  		 success: function(response) {
				  			console.log("RCINS_SAVE_RAW_RESPONSE:[" + response + "]");
				  			if(response!=null && response!="") 
				  					{ 
				  					  var jsonStr = JSON.parse(response);
				  					if(jsonStr.Status=="SessionExpired")
			  						{
			  							window.location.href = 'llm/ReLogin.jsp?unknownError=Your session has been killed. Please login again.';
			  							return;
			  						}
				  					  alert(jsonStr.Msg);
				  					  
				  					  if(jsonStr.Status=="S")
				  					  {
				  						  if(saveType=="E" )
				  					 	  {$window.location.href = 'llmDashboard.do?actionPerformed=getDashboard';}
				  						  else
				  						  { 
				  							var action="edit";
				  							if($scope.authMode == "A")
				  							 {
				  								action="view";
			  							 }
			  							 $window.location.href = "displayRcRmInsurance.sprg?screenId="+temp_screenId+"&mode="+temp_mode+"&screenName="+temp_screenName+"&action="+action;
			  							 
				  						  }
				  					  }
				  					  else{
				  						 responseFlag = "Y";
				  					  }
				  					}
				  			},
				  		 error: function() {
				  			responseFlag = "Y";
				  			alert(("SAVE SERVICE NOT AVAILABLE.").toUpperCase());
				  		 }
						});
						
			    }
			   }
		};
	 
	$scope.setValue= function(val)
	{
		 authStatus = val;
		 $scope.arApprove = val;
		  
	};	
    
});


