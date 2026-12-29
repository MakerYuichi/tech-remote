/*+  File NAME 	: dmPdeRcInsurance_controller.js
+  PURPOSE		: RC, RM and Insurance details screen under DM PDE
+  CREATED BY	: Devin
+  CREATION DATE	: 29-Dec-2026
+  INITIAL VERSION : 1.0.0.0
+  **********************************************************************************************************************************
+  VERSION NO   UPDATED BY       UPDATED ON      REASON FOR CHANGE
+  1.0.0.1		Sanchi Agarwal			29-Dec-2026		 RC, RM and Insurance tab UI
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

	// Fixed dropdown values as per specification
	$scope.rcStatusList = ["Received", "Pending"];
	$scope.yesNoList = ["Yes", "No"];
	$scope.insuranceTypeList = ["Fire", "Burglary", "Vehicle"];

	// RC details section
	$scope.rcDetails = {
		RC_STATUS : "",
		MODEL : "",
		ENGINE_NO : "",
		CHASSIS_NO : "",
		HP_DETAILS : "",
		RM_VISIT : "",
		RC_DOC_NAME : ""
	};

	// Insurance details grid
	$scope.insuranceList = [];

	// Auto-populated reference details (capitalisation / offline / insurance screen)
	$scope.autoDtls = {};

	$scope.AUTH_REMARKS  = !angular.isUndefined(dmPdeRcInsObj.authRemarks)?dmPdeRcInsObj.authRemarks:"";
	$scope.ENABLE_FLAG  = !angular.isUndefined(dmPdeRcInsObj.enableFlag)?dmPdeRcInsObj.enableFlag:"Y";
	$scope.arApprove  = !angular.isUndefined(dmPdeRcInsObj.authStatus)?dmPdeRcInsObj.authStatus:"A";

	if(dmPdeRcInsObj.P_RC_DTLS && dmPdeRcInsObj.P_RC_DTLS.length>0)
	{
		var rcObj = dmPdeRcInsObj.P_RC_DTLS[0];
		$scope.rcDetails.RC_STATUS = !angular.isUndefined(rcObj.RC_STATUS)?rcObj.RC_STATUS:"";
		$scope.rcDetails.HP_DETAILS = !angular.isUndefined(rcObj.HP_DETAILS)?rcObj.HP_DETAILS:"";
		$scope.rcDetails.RM_VISIT = !angular.isUndefined(rcObj.RM_VISIT)?rcObj.RM_VISIT:"";
		$scope.rcDetails.RC_DOC_NAME = !angular.isUndefined(rcObj.RC_DOC_NAME)?rcObj.RC_DOC_NAME:"";
	}

	if(dmPdeRcInsObj.P_INS_DTLS && dmPdeRcInsObj.P_INS_DTLS.length>0)
	{
		$scope.insuranceList = dmPdeRcInsObj.P_INS_DTLS;
	}

	if(dmPdeRcInsObj.P_AUTO_DTLS && dmPdeRcInsObj.P_AUTO_DTLS.length>0)
	{
		$scope.autoDtls = dmPdeRcInsObj.P_AUTO_DTLS[0];
	}

	// Auto populate RC read-only fields
	$scope.rcDetails.MODEL = !angular.isUndefined($scope.autoDtls.MODEL)?$scope.autoDtls.MODEL:"";
	$scope.rcDetails.ENGINE_NO = !angular.isUndefined($scope.autoDtls.ENGINE_NO)?$scope.autoDtls.ENGINE_NO:"";
	$scope.rcDetails.CHASSIS_NO = !angular.isUndefined($scope.autoDtls.CHASSIS_NO)?$scope.autoDtls.CHASSIS_NO:"";

	// Auto populate first year insurance details on capitalisation
	$scope.autoPopulateFirstYearInsurance = function()
	{
		if($scope.autoDtls.CAPITALISED_FLAG == 'Y' && $scope.insuranceList.length == 0)
		{
			var fundedFlag = "No";
			var structureVal = "";
			if(!angular.isUndefined($scope.autoDtls.STRUCTURE_TYPE))
			{
				structureVal = $scope.autoDtls.STRUCTURE_TYPE;
			}
			else if(!angular.isUndefined($scope.autoDtls.RENTAL_STRUCTURE))
			{
				structureVal = $scope.autoDtls.RENTAL_STRUCTURE;
			}
			else if(!angular.isUndefined($scope.autoDtls.REPAYMENT_MODE))
			{
				structureVal = $scope.autoDtls.REPAYMENT_MODE;
			}
			structureVal = (structureVal+"").toUpperCase();
			if(structureVal.indexOf("RENTAL") != -1 || structureVal.indexOf("OPE") != -1)
			{
				fundedFlag = "Yes";
			}

			$scope.insuranceList.push({
				INS_ID : "",
				INSURANCE_TYPE : "",
				INSURANCE_FUNDED : fundedFlag,
				INSURANCE_COMPANY : !angular.isUndefined($scope.autoDtls.INS_COMPANY)?$scope.autoDtls.INS_COMPANY:"",
				INSURANCE_POLICY_NO : !angular.isUndefined($scope.autoDtls.INS_POLICY_NO)?$scope.autoDtls.INS_POLICY_NO:"",
				INSURANCE_AMOUNT : !angular.isUndefined($scope.autoDtls.INS_PREM_AMNT)?$scope.autoDtls.INS_PREM_AMNT:"",
				INSURANCE_START_DT : !angular.isUndefined($scope.autoDtls.INS_START_DT)?$scope.autoDtls.INS_START_DT:"",
				INSURANCE_END_DT : !angular.isUndefined($scope.autoDtls.INS_END_DT)?$scope.autoDtls.INS_END_DT:"",
				INS_DOC_NAME : ""
			});
		}
	};
	$scope.autoPopulateFirstYearInsurance();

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
			INS_ID : "",
			INSURANCE_TYPE : "",
			INSURANCE_FUNDED : "",
			INSURANCE_COMPANY : "",
			INSURANCE_POLICY_NO : "",
			INSURANCE_AMOUNT : "",
			INSURANCE_START_DT : "",
			INSURANCE_END_DT : "",
			INS_DOC_NAME : ""
		});
	};

	$scope.removeInsuranceDetail = function()
	{
		if($scope.insuranceList.length > 0)
		{
			$scope.insuranceList.pop();
		}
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
	 				value="" ;   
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
	 				value="" ;    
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
						if(!document.getElementById(key).disabled)//1.0.0.5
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
		 var rc_dtls="RC_STATUS~MODEL~ENGINE_NO~CHASSIS_NO~HP_DETAILS~RM_VISIT~RC_DOC_NAME";
		 var ins_dtls="INS_ID~INSURANCE_TYPE~INSURANCE_FUNDED~INSURANCE_COMPANY~INSURANCE_POLICY_NO~INSURANCE_AMOUNT~INSURANCE_START_DT~INSURANCE_END_DT~INS_DOC_NAME";
		 var rcSaveStr=$scope.getSaveString(rc_dtls, "rcDetails");
		 rcSaveStr = rcSaveStr.substring(0,rcSaveStr.length-1);
		 var insSaveStr=$scope.getSaveString(ins_dtls, "insuranceList");
		 insSaveStr = insSaveStr.substring(0,insSaveStr.length-1);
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
			    	
						
						$.ajax({
				  		 url: "savePdeRcInsuranceDetail.sprg?isAjaxCalling=Y",
				  		 type: "post",
				  		 data:{
				  			RC_SAVE_STR : rcSaveStr,
				  			INS_SAVE_STR : insSaveStr,
				  			authRemarks : $scope.AUTH_REMARKS,
				  			authStatus : authStatus,
				  			screenId : $scope.tempScreenId  
				  		 }, 
				  		 ontext: document.body,
				  		 success: function(response) {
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
			  							 $window.location.href = "displayPdeRcInsurance.sprg?screenId="+temp_screenId+"&mode="+temp_mode+"&screenName="+temp_screenName+"&action="+action;
			  							 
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


