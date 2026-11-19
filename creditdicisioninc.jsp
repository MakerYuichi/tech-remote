<%@ page language="java" import="java.util.*" pageEncoding="ISO-8859-1"%>

<%@ include file="../include/includeTld.inc"%>
<!--  
	Version		Name			Date			Reason
	1.0.0.0.1	Himanshu		23-Apr-2021		CAM report section is not showing on the screen of customer limit Bug id:- 97942
	1.0.0.0.2	Himanshu		06-May-2021		Bug 98910 Go Back to screen disbaled on flag basis	
	1.0.0.0.3	jagannath		30-Sep-2021		add new dropdown for vendor to generate po
	1.0.0.4		Priyanka Soni	13-Jun-2022		CR - Two buttons will be available for PO report on DM sanction PO report - Goods and PO report - Service
	1.0.0.5		Priyanka Soni	03-Aug-2022		CR - PO report - Service button should be hide
	1.0.0.6     Viplou Dhali    27-SEP-2022	    Show "View QDE configuration" Btn on crediet decision of customer & customer limit
	1.0.0.7     Ahtesham Husain 19-DEC-2022     KYC Complaince
	1.0.0.8     Narottam Biswal 24-FEB-2023     CR - CreditDecision JSP must not have hardcoded configuration for digital signature
	1.0.0.9     Narottam Biswal 29-NOV-2023     CR - LEI Requirement
	1.0.0.10    Narottam Biswal 01-Oct-2024     CR:- PO and LOI for equipment
	1.0.0.11    Ahtesham Husain 01-Oct-2024     CR:- PO and LOI for equipment
	1.0.0.12    Ahtesham Husain 23-Oct-2024     Generate PO Goods Button disabled If GENERATE_COVERING_LETTER_PO value is N
	1.0.0.13    Ahtesham Husain 11-Nov-2024     PO loi button issue
	1.0.0.14     Ahtesham husain   11-Dec-2024    Generate PO button is disable for Passanger Car
	1.0.0.15    Ahtesham husain 21-Mar-2024    LOI and PO generate buttons are getting enabled on loading for Insurance delear.
	1.0.0.23    Nikhil Gupta	08-Sep-2026    Bug 166936 - Duplicate entry found again in the Transaction Report_DMFL02000143945 is appearing twice - Case Ref: INC-116788
	1.0.0.24    Sanchi Agarwal  19-Nov-2026    CR - MLA Agreement Information: mandatory field validation for MKT user; credit decision and remarks validation temporarily commented for testing
-->
<script type="text/javascript">			
			var validationData = new Array();
			var savePoLoiStr="";  //1.0.0.10
			var dsFlag='<%=(String)session.getAttribute("DIGITAL_SIGNATURE_FLAG") %>';
			
<%
					int j = 0;
				     java.util.HashMap map2=(java.util.HashMap)application.getAttribute("mapScreenFieldsXRules");
				     java.util.ArrayList list2=(java.util.ArrayList)map2.get("1000000086");
				      if(list2!=null)
				      {
				      		java.util.Iterator itr=list2.iterator();
						     while(itr.hasNext())
						     {
						     	qc.common.dto.ScreenFieldsXRulesDTO  screenFieldsXRulesDTO=(qc.common.dto.ScreenFieldsXRulesDTO)itr.next();
						     	%>
						     	 	validationData[<%=j%>] =new Array(10);
						     	 	try
						     	 	{
						     	 		
							     		validationData[<%=j%>][0]   = "<%=screenFieldsXRulesDTO.getScreenId() %>";
	
							     		
							     	    validationData[<%=j%>][1]   = "<%=screenFieldsXRulesDTO.getJspObjectName() %>";
							     		validationData[<%=j%>][2]   = "<%=screenFieldsXRulesDTO.getViewMode() %>";
							     		validationData[<%=j%>][3]   = "<%=screenFieldsXRulesDTO.getCondition() %>";
							     		validationData[<%=j%>][4]   = "<%=screenFieldsXRulesDTO.getActionName() %>";
							     		validationData[<%=j%>][5]   = "<%=screenFieldsXRulesDTO.getActive() %>";
							     		validationData[<%=j%>][6]   = "<%=screenFieldsXRulesDTO.getJspObjectKey() %>";
							       		validationData[<%=j%>][7]   = "<%=screenFieldsXRulesDTO.getJspObjectResource() %>";
							     		validationData[<%=j%>][8]   = "<%=screenFieldsXRulesDTO.getValidationType() %>";
							     		validationData[<%=j++%>][9] = '<bean:message bundle="<%=screenFieldsXRulesDTO.getJspObjectResource()%>" key = "<%=screenFieldsXRulesDTO.getJspObjectKey()%>"/>';
							     		
							     		
							     		
							    
							     	}
							     	catch(err)
							     	{
							     		alert("ERROR");
							     	}
							     	
						     	<%
						     }
				      	
				      }
%>
			
			<%-- var sanctionAmtFromProsIncDtl = <%= request.getAttribute("sanctionAmtFromProsIncDtl")%> --%>
			
			var tempData = new globalData();
			
			//function called to disable refresh functionality
			document.onkeydown=checkKeys;
			document.oncontextmenu = new Function ("return false");
		
			var assetCost = '<%= request.getAttribute("assetCost")%>';
			var loanToValue = '<%= request.getAttribute("loanToValue")%>';
			
			
			// add by manoj on 1 Feb   sAppDate
			
			
			// end by manoj
			
			
			
			function checkForm()
			{
			   <% if(("N").equals((String)request.getAttribute("CamFlag")))
       			{
       		   %>       			
				 var objToFocus=null;
				 tempData.errorMessages="Errors:";
				 checkMandatory();				 
			if(document.forms[0].decisionDateTime.value!="")
	 		{
				 CompareTwoDatesLess(document.forms[0].decisionDateTime,document.forms[0].sAppDate,"Decision Date","Application Date");
				 CompareTwoDatesGreater(document.forms[0].decisionDateTime,document.forms[0].sBusinessDate,"Decision Date","Business Date");
			}
	 		else{
	 		       
	 				tempData.errorMessages+="\n"+"Please Enter Decision Date."; 
	 				
				}	  


               <logic:notEmpty name="StaticInfo">
               		<logic:equal name="entityId" value="1000000001">
				     document.forms[0].sDisbDate.value='<bean:write name ="StaticInfo" property="loanDisbursalDate"/>' ;
			/* 	      if(dateComparison(document.forms[0].decisionDateTime ,document.forms[0].sDisbDate ))
	 		{
					     tempData.errorMessages = tempData.errorMessages +  '\n' +  " Decision Date  should  be  not greater than Disbursal Date : " + document.forms[0].sDisbDate.value;
			} */	</logic:equal>
			    </logic:notEmpty>
	 				
				if(document.forms[0].creditDecisionStatus.selectedIndex==1)
	      		{
	      			
	      			if(document.forms[0].sanctionedAmount.value=="" || document.forms[0].sanctionedAmount.value=="0")
	      			{ 	      			  
	      			  
	      			    tempData.errorMessages=tempData.errorMessages+"\n"+"Please go to Loan Detail and enter Sanctioned Loan Amount there.";
	      			    var givenLoanAmt =document.forms[0].sanctionedAmount.value;
					    checkValueBetween(document.forms[0].sanctionedAmount,minimumLoan,maximumLoan,'<bean:message bundle="losApplicationResource" key="los.creditDecision.SanctionedAmount"/>');
	      			  	
	      			}
	      			
      				if(document.forms[0].creditDecisionStatus.selectedIndex==1)
		      		{
		      			if('<bean:write name="companyName"/>'=="DECIMUS")
						{		
			      			if(tempData.isCPVCompleted == 'N' && document.forms[0].sanctionedAmount.value>=100000)
							{
								tempData.errorMessages = tempData.errorMessages +'\n'+ "Please complete all CPV verifiation to sanction loan amount greater than 1 Lacs.";
								
							}
		      			}
		      		}
		      	}	
      			
					var minimumLoan =<%=request.getAttribute("req_MinLoan")%>
				    var maximumLoan =<%=request.getAttribute("req_MaxLoan")%>
				    var givenLoanAmt =document.forms[0].sanctionedAmount.value;	
				    var productCategory="";
				    <logic:notEmpty name="StaticInfo">
				    	<logic:equal name="entityId" value="1000000001">
				    	productCategory='<bean:write name="StaticInfo" property="productCategory"/>';
				    	</logic:equal>
				    </logic:notEmpty>
				    
				    	   
				    if(productCategory!='1000000002')   /// this condition for microfinance
			        {
					  checkValueBetween(document.forms[0].sanctionedAmount,minimumLoan,maximumLoan,'<bean:message bundle="losApplicationResource" key="los.creditDecision.SanctionedAmount"/>');
					}
					//valueNotGreaterThan(document.forms[0].sanctionedAmount,'<bean:message bundle="losApplicationResource" key="los.creditDecision.SanctionedAmount"/>',sanctionAmtFromProsIncDtl);
					<%
					}
					else
					{
					%>
					
					var objToFocus=null;
					var ddCRO = document.getElementById("actionbycrofficer");
		            var ddRJT = document.getElementById("rejectcode");
		   
		     
		 
				tempData.errorMessages="Errors:";
				 // checkMandatory();
				
				 // CompareTwoDatesLess(document.forms[0].Date,document.forms[0].sAppDate,"Date","Application Date");
				 if(dateComparison(document.forms[0].sAppDate, document.forms[0].Date  ))
				      {   
					     tempData.errorMessages = tempData.errorMessages +  '\n' +  " Decision Date  should not be Less than Application Date";
			           }
				
				 
				 // CompareTwoDatesGreater(document.forms[0].Date,document.forms[0].sBusinessDate,"Date","Business Date");
				 if(dateComparison(document.forms[0].sBusinessDate, document.forms[0].Date ))
				      {   
					     tempData.errorMessages = tempData.errorMessages +  '\n' +  " Decision Date  should not be Less than Business Date" ;
			           }
				  
				   <logic:notEmpty name="StaticInfo">
				   		<logic:equal name="entityId" value="1000000001">
				     		document.forms[0].sDisbDate.value='<bean:write name ="StaticInfo" property="loanDisbursalDate"/>' ;
				        
				     /*  if(dateComparison(document.forms[0].Date ,document.forms[0].sDisbDate ))
				      {   
					     tempData.errorMessages = tempData.errorMessages +  '\n' +  " Decision Date  should  be  not greater than Disbursal Date : " + document.forms[0].sDisbDate.value;
			           } */
			           	</logic:equal>
			    </logic:notEmpty>
			    //Start by 1.0.0.7
			    <logic:notEmpty name="userType">
					<logic:equal name="userType"  value="MKT">
						<logic:equal name="BeneAuthflag" value="N">
						  	var productType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].PRODUCT;
							var entityType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ENTITY_TYPE;
						  	if((document.getElementById("benAuthFlg_temp").checked) == false && document.getElementById("actionbycrofficer").value !="1000000002" && productType == "FL" && entityType == "NON-INDIVIDUAL" )
							{
							    tempData.errorMessages = tempData.errorMessages +  '\n' +  " authorized signatory and beneficiary details are not available";
							//alert(("authorized signatory and beneficiary details are not available .").toUpperCase());
							//return;
							}
						  	
					  </logic:equal>
					</logic:equal>
				</logic:notEmpty>
				//End by 1.0.0.7
				//start 1.0.0.9
				<logic:notEmpty name="userType">
				
					<logic:equal name="userType"  value="MKT">
					
					<logic:notEmpty name="leiExistflag">
					
						<logic:equal name="leiExistflag" value="N">
						  	var productType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].PRODUCT;
							var entityType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ENTITY_TYPE;
						  
						  	
						  	if((document.getElementById("leiFlag").checked) == false && document.getElementById("actionbycrofficer").value !="1000000002" && productType == "FL" && entityType == "NON-INDIVIDUAL" )
							{
							    tempData.errorMessages = tempData.errorMessages +  '\n' +  "LEI Code or LEI Undertaking is not available or is expired";
							
							}
						  
					  </logic:equal>
					  </logic:notEmpty>
					</logic:equal>
					
				</logic:notEmpty>
				//end 1.0.0.9
	
			    // 1.0.0.24 temporarily commented to allow save without credit decision for MLA section testing
		    /*
		    if(ddCRO.options[ddCRO.selectedIndex].value == "0")
		    {	    
		      
		      tempData.errorMessages = tempData.errorMessages +  '\n' + "Please Select the Credit Officer Decision.";
		      document.forms[0].actionbycrofficer.focus();		      
		     
		    }  
		       
		     if(ddCRO.options[ddCRO.selectedIndex].value == 1000000002)
		    {
		      if(ddRJT.options[ddRJT.selectedIndex].value == "0")
		      {
		       
		         tempData.errorMessages = tempData.errorMessages +  '\n' + "Please Select the Reject Code. ";
		         document.forms[0].actionbycrofficer.focus();
		      }
		     
		    }   
		       
		      if(document.forms[0].remark.value == "")
		      {
		        tempData.errorMessages=(tempData.errorMessages).replace("Errors:","");
		        tempData.errorMessages = tempData.errorMessages +  '\n' + "Please fill in the remarks section.";
		       document.forms[0].remark.focus();
		        
						
	      		}
	      		*/
	      		  		

	      		<%
	      		}
	      		%>
	      	   for (var i=1;i<len;i++)
				{
				if(document.getElementById('remarks'+i))
				{
				 if(document.getElementById('remarks'+i).value==="")
				  {
				    tempData.errorMessages = tempData.errorMessages +  '\n' + "SANCTION DETAIL DESCRIPTION MUST BE SPECIFIED.";
				  }
				 }
				}
			}
			
			
			function saveData(saveType)
			{
				entityName="";
				<logic:equal name="entityId" value="1000000001">
				entityName="Loan";
				</logic:equal>	
				<logic:equal name="entityId" value="1000000004">
				entityName="Limit";
				</logic:equal>
				// Changes By Apurva on 11th jan 2018 1.0.0.0.1///
				<logic:equal name="entityId" value="1000000007">
				entityName="Customer Limit";
				</logic:equal>	
				<logic:equal name="entityId" value="1000000006">
				entityName="GROUP Limit";
				</logic:equal>	
				<logic:equal name="entityId" value="1000000008">
				entityName="DM";
				if(!limitChanged){//added by 1.0.0.21
					if(document.getElementById("limitEditId").value == "Y" && firstLevel){
						if(document.getElementById("limitCode").value == JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].CUSTOMER_LIMIT_CODE){
							alert("KINDLY SELECT NEW LIMIT.");
							return;
						}
					}	
				}
				//add end by 1.0.0.21
				//1.0.0.22 add start
				if(document.getElementById("sdAmtExemptFlg_temp").checked == true){
					document.forms[0].sdAmtExemptFlg.value = 'Y';
				}
				else{
					document.forms[0].sdAmtExemptFlg.value = 'N';
				}
				//1.0.0.22 add end
				//Start 1.0.0.7
				if(document.getElementById("benAuthFlg_temp")){
					if(document.getElementById("benAuthFlg_temp").checked == true){
						document.forms[0].beneAuthExemptflgTemp.value = 'Y';
					}
					else{
						document.forms[0].beneAuthExemptflgTemp.value = 'N';
					}
				}
				//End 1.0.0.7
				</logic:equal>	
				
				//Start by 1.0.0.7
				if(document.getElementById("benAuthFlg_temp")){
				 if(document.getElementById("benAuthFlg_temp").checked == true)
					{
					 if(document.forms[0].beneAuthExemptReason.value=='' || document.forms[0].beneAuthExemptReason.value==null)
						{
							alert(("Please enter Override Beneficiary/Auth Signatory check Reason.").toUpperCase());
							return ;
						}
					}
				}
				//End by 1.0.0.7
				//start by 1.0.0.9
				if(document.getElementById("leiFlag")){
					if(document.getElementById("leiFlag").checked == true){
						document.forms[0].leiReasonFlag.value = 'Y';
					}
					else{
						document.forms[0].leiReasonFlag.value = 'N';
					}
				}
				
				if(document.getElementById("leiFlag")){
					 if(document.getElementById("leiFlag").checked == true)
						{
						 if(document.forms[0].leiReason.value=='' || document.forms[0].leiReason.value==null)
							{
								alert(("Please enter Override LEI details Reason.").toUpperCase());
								return ;
							}
						}
					}
				//end by 1.0.0.9
				document.forms[0].sChannelType.value = document.forms[0].sourceChannelType.value;
			  	
			  	document.forms[0].sChannelName.value = document.forms[0].sourceChannelName.value;
			  	
			  	document.forms[0].sAgentName.value = document.forms[0].sourceAgentName.value;
			  	if(document.getElementById("Date")!=undefined)
			  	{
				  	if(document.getElementById("Date").disabled == false)
					{
						if(document.forms[0].Date.value=='')
						{
							alert(("Please enter a decision date.").toUpperCase());
							return ;
						}
						if(document.forms[0].Date!=null && document.forms[0].Date.value!='' && document.forms[0].Date.value!=undefined)
						{
							if(validateDate1(document.forms[0].Date,"Date error"))
							{
							}
							else
							{
								alert(("Please enter a valid date format.").toUpperCase());
								return ;
							}
						}
					}
			   }
             var screenid=<%= request.getParameter("screenId")%>
		        
		         if(screenid!="1000000086")
		         {
				   if(document.getElementById("Date1").disabled == false)
				  {
					if(document.getElementById("Date1").value=='')
					{
						alert(("Please enter a decision date.").toUpperCase());
						return ;
					}
					if(document.getElementById("Date1")!=null && document.getElementById("Date1").value!='' && document.getElementById("Date1").value!=undefined)
					{
						if(validateDate1(document.getElementById("Date1"),"Date error"))
						{
						}
						else
						{
							alert(("Please enter a valid date format.").toUpperCase());
							return ;
						}
			        }
			    }
			  	
			  	}
			  <% if(("Y").equals((String)request.getAttribute("CamFlag")))
       			{%>
       			
			   if( ! saveCrlavel())
				{
					return;
				}
				 <%
				 }
				 %>   
			    
				checkForm();
				//start 1.0.0.10
				//need to add try catch because same jsp being used from customer limt-> cr decision
				try {
				 window.validatePoLoi();
				 savePoLoiStr= window.saveTableDataPoLoi();
				 
				 <logic:notEmpty name="userType">
					
					<logic:equal name="userType"  value="MKT">
					var temp_StaticInfo = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0];
			  		if(temp_StaticInfo.ASSET_CATEGORY_ID!=null &&  "1000000003" == temp_StaticInfo.ASSET_CATEGORY_ID){
					 alert(("Kindly upload the documents related to LOI/PO Annexure, if not already.").toUpperCase());
			  		}
					</logic:equal>
					
				</logic:notEmpty>
				 <logic:notEmpty name="userType">
					
					<logic:equal name="userType"  value="OPS">
					var temp_StaticInfo = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0];
			  		if(temp_StaticInfo.ASSET_CATEGORY_ID!=null &&  "1000000003" == temp_StaticInfo.ASSET_CATEGORY_ID){
					 alert(("Kindly upload the documents related to LOI/PO Annexure, if not already.").toUpperCase());
			  		}
					</logic:equal>
					
				</logic:notEmpty>
				// 1.0.0.24 start - MLA Agreement Information mandatory field validation for MKT user
				// Blocks recommendation until MLA Number, MLA Date, Authorized Person (Lessee) and (Lessor) are filled.
				// Applies only when section is visible (Equipment asset category, per mlaSectionAssetCatArr config).
				<logic:notEmpty name="userType">
					<logic:equal name="userType" value="MKT">
					try {
						var temp_StaticInfo_mla = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0];
						if(temp_StaticInfo_mla.ASSET_CATEGORY_ID != null && mlaSectionAssetCatArr.indexOf(temp_StaticInfo_mla.ASSET_CATEGORY_ID) !== -1) {
							if(document.getElementById("mlaNumber") && (document.getElementById("mlaNumber").value == null || document.getElementById("mlaNumber").value.trim() == "")) {
								tempData.errorMessages = tempData.errorMessages + "\nMLA NUMBER IS MANDATORY.";
							}
							if(document.getElementById("mlaDate") && (document.getElementById("mlaDate").value == null || document.getElementById("mlaDate").value.trim() == "")) {
								tempData.errorMessages = tempData.errorMessages + "\nMLA DATE IS MANDATORY.";
							}
							if(document.getElementById("authorizedPersonLessee") && (document.getElementById("authorizedPersonLessee").value == null || document.getElementById("authorizedPersonLessee").value.trim() == "")) {
								tempData.errorMessages = tempData.errorMessages + "\nAUTHORIZED PERSON (LESSEE) IS MANDATORY.";
							}
							if(document.getElementById("authorizedPersonLessor") && (document.getElementById("authorizedPersonLessor").value == null || document.getElementById("authorizedPersonLessor").value.trim() == "")) {
								tempData.errorMessages = tempData.errorMessages + "\nAUTHORIZED PERSON (LESSOR) IS MANDATORY.";
							}
						}
					} catch(err) {
						console.log("MLA validation error: " + err);
					}
					</logic:equal>
				</logic:notEmpty>
				// 1.0.0.24 end
				}catch(err) {
					 console.log("changes for cr decision page");
				}
				 //end 1.0.0.10
				                                                                                                                                                                                          
 				if(tempData.errorMessages!="Errors:")
				{
					alert((tempData.errorMessages).toUpperCase());
					return;
				}	
				<% if(("N").equals((String)request.getAttribute("CamFlag")))
       			{
       			%>
				if(document.forms[0].creditDecisionStatus.value==1000000002 && document.forms[0].creditReject.value==0)
				 {
				    alert(("Reject Code must be selected.").toUpperCase());
				    return ;
				 }  
				<%
				 }
				 %>  
				 		/* var temp_EntityId="<bean:write name="entityId"/>";
				 		if(temp_EntityId=="1000000007" )
	                  {
					   $.ajax({
							 url: "creditDecision.do?actionPerformed=getValidCrDecision",
							 type: "post",
							 data:{
								 disStatus:document.getElementById("actionbycrofficer").value
								   
								  }, 
							 ontext: document.body,
							 success: function(response) {
								if(response!=null && response!="") 
										{  var jsonStr = JSON.parse(response);
			  					 
			  					         if(jsonStr.status =="S")
			  						     {
									  	      saveToProcessed(saveType);
											  
											  }
										  else
											  {
											  
											    alert(jsonStr.msg);
											    return;
											  }
										}}});
                           }
                           else
                           { */
                               saveToProcessed(saveType);
                         //  }
				
								
			}
			
			
			function saveToProcessed(saveType)
			{
			
			
			  var bool=confirm(("Have you checked the "+entityName+" details?").toUpperCase());
				if(bool)
				{
				<% if(("N").equals((String)request.getAttribute("CamFlag")))
       			{%>
						if(document.forms[0].creditDecisionStatus.value==1000000001)
			      		{
			      	  		var bool = confirm(("This activity will approve the "+entityName+". Do you want to continue ?").toUpperCase());
			      	  	}
			      	  	else if(document.forms[0].creditDecisionStatus.value==1000000002)
			      	  	{
			      	  		var bool = confirm(("This activity will reject the "+entityName+". Do you want to continue ?").toUpperCase());
			      	  	}
			      	  	else if(document.forms[0].creditDecisionStatus.value==1000000003)
			      	  	{
			      	  		var bool = confirm(("This activity will Pending the "+entityName+". Do you want to continue ?").toUpperCase());
			      	  	}
		      	  	<%
		      	  	}
		      	  	else
		      	  	{
		      	  	%>
		      	  	if(document.forms[0].actionbycrofficer.value==1000000001)
		      		{
		      	  		var bool = confirm(("This activity will hold the "+entityName+". Do you want to continue ?").toUpperCase());
		      	  	}
		      	  	else if(document.forms[0].actionbycrofficer.value==1000000002)
		      	  	{
		      	  		var bool = confirm(("This activity will reject the "+entityName+". Do you want to continue ?").toUpperCase());
		      	  	}
		      	  	else if(document.forms[0].actionbycrofficer.value==1000000003)
		      	  	{
		      	  		var bool = confirm(("This activity will recommend for the next Level of credit Decision  Do you want to continue ?").toUpperCase());
		      	  	}
		      	  	else if(document.forms[0].actionbycrofficer.value==1000000004)
		      	  	{
		      	  		var bool = confirm(("This activity will approve the "+entityName+". Do you want to continue ?").toUpperCase());
		      	  	}
		      	  	<%
		      	  	}
		      	  	%>
				   	
				   if(bool)
				   { 
							enableAllElements();
							getData(); 	           		
	           				deletedId=deletedId.substring(1);
	           				
	           				 
	                 
	                 if(responseFlag=="Y")
	                 {
	                        responseFlag="N";
	                        //1.0.0.23 start
	                        <% if(request.getParameter("screenId") != null && "1000000086".equals(request.getParameter("screenId"))) { %>
	                        var dmSanctionSaveOverlay = document.getElementById("loading");
	                        if(dmSanctionSaveOverlay != null)
	                        {
	                        	dmSanctionSaveOverlay.style.display = "block";
	                        }
	                        var dmSanctionMenu = document.getElementById("menu");
	                        if(dmSanctionMenu != null)
	                        {
	                        	var dmSanctionTabLinks = dmSanctionMenu.getElementsByTagName("a");
	                        	for(var dmTabIdx=0; dmTabIdx<dmSanctionTabLinks.length; dmTabIdx++)
	                        	{
	                        		dmSanctionTabLinks[dmTabIdx].onclick = function(){ return false; };
	                        		dmSanctionTabLinks[dmTabIdx].href = "javascript:void(0)";
	                        	}
	                        }
	                        <% } %>
	                        //1.0.0.23 end
	                        document.forms[0].action="creditDecision.do?actionPerformed="+saveType+"&deletedId="+deletedId+"&screenId="+<%= request.getParameter("screenId")%>;  //1.0.0.10+"&savePoLoiStr="+savePoLoiStr
	                        //1.0.0.10 start
		           			 var element1 = document.createElement("input"); 
		           			element1.name="savePoLoiStr";
		           			element1.value=savePoLoiStr;
		           			document.forms[0].appendChild(element1);
		           			//1.0.0.10 end
						    document.forms[0].method = "post";
					  		document.forms[0].submit();
					  }
					  else
					  {
					  		 alert(("Already in Process...").toUpperCase());
						      return;
					  }
					  			
					}
					else
					{
						return;
					}
				}
				else
				{
					return;
				}
			}
			
			
			
			function disableAllElementCRdecision()
		    {
		    	
		    	<logic:notEmpty name = "screenModes">
		    	if('Y'== '<bean:write name = "screenModes" property="loanSubStatus" />')
		    	{
		    	   document.getElementById("msg").style.display="block";
		    	}
			    	if('Y'== '<bean:write name = "screenModes" property="viewMode" />')
					{
			    		
				    	for(count=0; count < document.forms[0].elements.length; count+=1)
				        {
				        	theelement = document.forms[0].elements[count];
				        	if(theelement.name != null && theelement.name != "btn_one")
				            {
				            	theelement.disabled = true;
				            }
				           if(theelement.name == "btnSanction" || theelement.name == "btnCAM" || theelement.name == "btnPO" || theelement.name == "btnqDEConfig") /* 1.0.0.4,1.0.0.6  */// 1.0.0.5 || theelement.name == "btnPOServices") 
				             {
				            	theelement.disabled = false;
				           }
				          
				           if(theelement.name == "btnPO" || theelement.name == "btnEmail") /* 1.0.0.4 */// 1.0.0.5 || theelement.name == "btnPOServices")
				             {
				        	   
				            	theelement.disabled = false;
				           }
				           
				            if(theelement.name == "dm_mailPOTo")
				             {
				            	theelement.disabled = false;
				           }
				            if(theelement.name == "dm_mailPOCC")
				             {
				            	theelement.disabled = false;
				           }
				            
				            //add by 1.0.0.0.3
				            if(theelement.name == "vendorId")
				             {
				            	theelement.disabled = false;
				           }
				            //end by 1.0.0.0.3
				            //1.0.0.22 add start
				            if(loc_staticInfo!=null && loc_staticInfo!="")//add by 1.0.0.0.1
				            {
				            	if((JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DISABLE_ONLINE_PYMNT_FLG == "N") && (theelement.name == "onlinePaymentType" || theelement.id == "initiateBtn" || theelement.id == "updatePmntBtn"))
				             	{
				            		theelement.disabled = false;
				         	  	}
							}
				            //1.0.0.22 add end
				            
				           
				        }
				  
				  
				         disabledSaveLink();
				   }
			   </logic:notEmpty>
			   //1.0.0.17 start
			   if(loc_staticInfo!="" && loc_staticInfo!=null)
			   {
			  		var temp_StaticInfo = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0];
			  		if(temp_StaticInfo.ASSET_CATEGORY_ID!=null &&  "1000000003" == temp_StaticInfo.ASSET_CATEGORY_ID){
				    		/* if(document.forms[0].btnPO){// commented by 1.0.0.20
					    		document.forms[0].btnPO.disabled="true";
							} 
							if(document.forms[0].btnEmail){
				    		document.forms[0].btnEmail.disabled="true";
				    		}*/
				    	}//1.0.0.17 end
				    	if(temp_StaticInfo.TRANSFER_FLG!=null &&  temp_StaticInfo.TRANSFER_FLG=="WITHOUT" || temp_StaticInfo.TRANSFER_FLG=="EXTENSION"){ //1.0.0.19	 start
				    		 if(document.forms[0].btnPO){
					    		document.forms[0].btnPO.disabled="true";
							} // 1.0.0.19	 end
							/* 1.0.0.4 start*/ //1.0.0.5 
				    		 /* if(document.forms[0].btnPOServices){
						    		document.forms[0].btnPOServices.disabled="true";
								} */
				    		 /* 1.0.0.4 end*/
				    	}
				}
		    	
		    }
			
			
			
			
			function reset()
			{
			
				setTime();
				applyReadOnlyRules(document);
				
				//1.0.0.22 start
				<logic:equal name="entityId" value="1000000008">
				//add by 1.0.0.0.2
				if(JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].TRANSFER_FLG)
					{
						if(JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].TRANSFER_FLG=="WITHOUT")
						{
						document.forms[0].goToBack.disabled=true;
						document.forms[0].screenID.disabled=true;
						}
					}	
				//	end by 1.0.0.0.2
				disabeldInitiateBtn(JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DISABLE_ONLINE_PYMNT_FLG);
	   			//getPaymentDtl();
				if(document.forms[0].sdExistFlg.value == 'N'){
					document.getElementById("sdAmtExemptFlg_temp").disabled = true;
					document.getElementById("sdExemptReasonId").disabled = true;
				}
				else{
					document.getElementById("sdAmtExemptFlg_temp").disabled = false;
					document.getElementById("sdExemptReasonId").disabled = false;
				}
				
				if(document.forms[0].sdAmtExemptFlg.value == 'Y'){
					document.getElementById("sdAmtExemptFlg_temp").checked = true;
				}
				else{
					document.getElementById("sdAmtExemptFlg_temp").checked = false;
				}
				//Start by  1.0.0.7
				if(document.forms[0].beneAuthExemptflgTemp.value == 'Y'){
					document.getElementById("benAuthFlg_temp").checked = true;
				}
				else{
					document.getElementById("benAuthFlg_temp").checked = false;
				}
				//End 1.0.0.7
				//start 1.0.0.9
				if(document.forms[0].leiReasonFlag.value == 'Y'){
					document.getElementById("leiFlag").checked = true;
				}
				else{
					document.getElementById("leiFlag").checked = false;
				}
				//end 1.0.0.9
				if(JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DM_STATUS == "CLOSED" || JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DM_STATUS == "FORECLOSED" || JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DM_STATUS == "CANCELLED" || JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DM_STATUS == "REJECT" || JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DISABLE_ONLINE_PYMNT_FLG == "Y"){//sunny
					document.getElementById("ONLINE_PAYMENT_TYPE").disabled = true;
					document.getElementById("initiateBtn").disabled = true;
					document.getElementById("updatePmntBtn").disabled = true;
					//add start by sunny
					if(JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].DISABLE_ONLINE_PYMNT_FLG == "Y"){
						document.getElementById("sdAmtExemptFlg_temp").disabled = true;
						document.getElementById("sdExemptReasonId").disabled = true;
					}
					//add end by sunny
				}
				else{
					document.getElementById("ONLINE_PAYMENT_TYPE").disabled = false;
					document.getElementById("initiateBtn").disabled = false;
					document.getElementById("updatePmntBtn").disabled = false;
				}
				</logic:equal>
				//1.0.0.22 end
				
				//1.0.0.20 add start
				toggleLimitLov();
				
				if(document.getElementById("limitCode")){
					if(document.getElementById("limitEditId").value == 'Y'){
						limitChanged = true;//1.0.0.21	
					}
					else{
						limitChanged = false;//1.0.0.21																
					}
					
				getLimitDtls(document.forms[0].limitCode.value);
				}
				 <%
				 String[][] crLevel =(String[][])request.getAttribute("DesignData"); 
				 if(crLevel[0][7].equals("E"))
				 {
				 %>
				 firstLevel = true;
				if(document.getElementById("limitEditId")){									
				 	document.getElementById("limitEditId").disabled = false;
				   	document.getElementById("limitDetailsSecID").style.display = "block";
				}
				
				   <%
				 }
				 else{
				   %>
				   firstLevel = false;
				   if(document.getElementById("limitEditId")){
				   	document.getElementById("limitEditId").disabled = true;//btnLimitEdit
				   	document.getElementById("btnLimitEdit").disabled = true;
				   	document.getElementById("limitDetailsSecID").style.display = "none";
				   }
				   
				 //Start Hemant 1.0.0.7
					 if(document.getElementById("benAuthFlg_temp")){
							  	document.getElementById("benAuthFlg_temp").disabled = true;
							  	document.getElementById("beneAuthExemptReasonId").disabled = true;
						}
					//End Hemant 1.0.0.7
					//start 1.0.0.9
					 if(document.getElementById("leiFlag")){
						  	document.getElementById("leiFlag").disabled = true;
						  	document.getElementById("leiDetailReasonId").disabled = true;
					}
					//end 1.0.0.9
				   
				   
				   <%
				 }
				   %>
				   if(document.getElementById("limitEditId")){
					   var staticInfoObj = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0];
					   if(staticInfoObj.TRANSFER_FLG != null && staticInfoObj.TRANSFER_FLG != "NEW"){
						   
								document.getElementById("limitEditId").disabled = true;
					   }
				   }				   
				//1.0.0.20 add end
				 document.forms[0].sBusinessDate.value="<bean:write name ="llmSessionUserInformationDTO" property="businessDate"/>";
				
				var sctype = document.forms[0].sChannelType.value;
				var scname = document.forms[0].sChannelName.value;
				var scagent = document.forms[0].sAgentName.value;
				
				<logic:notEmpty name="IMDMsg">
		              alert(("<bean:write name="IMDMsg"/>").toUpperCase());
		        </logic:notEmpty> 
				
				
				<logic:notEmpty name="deviationMsg">
		              alert(("<bean:write name="deviationMsg"/>").toUpperCase());
		        </logic:notEmpty>  
				
				<logic:notEmpty name="forwardURLMsg">
			          alert(("<bean:write name="forwardURLMsg"/>").toUpperCase());
			     </logic:notEmpty>  
			  
			 
				<%
				if(request.getAttribute("isCPVCompleted")!=null && request.getAttribute("isCPVCompleted")!="" )
				{
					String isCPV = request.getAttribute("isCPVCompleted").toString();
				%>	
					<%-- alert("isCPV : "+"<%=isCPV%>"); --%>
					//alert("Before tempData.isCPVCompleted : "+tempData.isCPVCompleted);
					tempData.isCPVCompleted = "<%=isCPV%>";
					//alert("After tempData.isCPVCompleted : "+tempData.isCPVCompleted);
				<%}
				else
				{
				%>	//alert("Not Found ");			
				<%}%>
				   
				<%
			  if(("N").equals((String)request.getAttribute("CamFlag")))
       			{%>
			  	document.forms[0].creditDecisionStatus.value="0";
			  	document.forms[0].remark.value="";
			  	document.forms[0].creditReject.value="0";
			  	disableAllElementCRdecision();
			  	document.forms[0].remark.disabled=false;
			  	
			  	<%
			  	}
			  	%>
			  
			     	<logic:notEmpty name="loanStatusName" scope="session">
						alert(('<bean:write name="loanStatusName" scope="session"/>').toUpperCase());
					</logic:notEmpty>
					<% session.removeAttribute("loanStatusName"); %>
					<logic:notEmpty name="negative">
						alert(("Some of Verifications are in negative Stage.").toUpperCase());
					</logic:notEmpty>
			  	
			  	   //the following function is used to set tootip of text box in case it is disabled
	   				setTitle(document);	
	   				     
	   				disableAllElementCRdecision();
	   				
	   			//Start 1.0.0.11
	   			//need to handle null and blank because same jsp being used from customer limt-> cr decision
	   				 if(loc_staticInfo!=null && loc_staticInfo!="" &&
	   		   				 JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ASSET_CATEGORY_ID== "1000000003")
	                   {
					   <%
					   if("D".equals(crLevel[0][7]) &&  "1000000003".equals(crLevel[0][2]))
						 {
						 %>
						 $("#poLoiDetails :input").attr("disabled", true); //1.0.0.10
						if(document.getElementById("btnLOI")){									
						 	document.getElementById("btnLOI").disabled = false;
						 	
						}
						
					   <%
					 }
					 else{
					   %>
					   if(document.getElementById("btnLOI")){									
						 	document.getElementById("btnLOI").disabled = true;
						}
					   
					   <%
					 }
					   %>

					   <%
					   if(("N").equals((String)request.getAttribute("ShowPo")))
						 {
						 %>
						if(document.getElementById("vendorId")){									
						 	document.getElementById("vendorId").disabled = true;
						}
					   <%
					 }
					 else{
					   %>
					   if(document.getElementById("vendorId")){									
						 	document.getElementById("vendorId").disabled = false;
						}
					   
					   <%
					 }
					   %>
	                   }
					 //End 1.0.0.11
	   				
	   				<logic:notEmpty	name="activityCompleted">
	   				document.getElementById("CreditOfficerHistory").disabled=false;
	   				</logic:notEmpty>
	   				
	   				document.forms[0].sSplTrmsCond.disabled=true;
	   				
	   				<logic:equal name ="activityInfo" property="activityMode" value ="V">
						document.getElementById("btnSanction").disabled=false;
					</logic:equal>
	   			
					//1.0.0.22 add start
	   			for (i=0; i< SdPaymentArr.length; i++)
			    {
				  	document.forms[0].onlinePaymentType.options[document.forms[0].onlinePaymentType.options.length]= new Option(SdPaymentArr[i][1] ,SdPaymentArr[i][0] );
			    }
	   			
				//1.0.0.22 add end	   			
	   			for (i=0; i< AgencyTypeArr.length; i++)
			    {
			    	//alert("Agency Type 2nd index :"+AgencyTypeArr[i][2]+"    Agency Type 1st Index : "+AgencyTypeArr[i][0]);
				  	document.forms[0].sourceChannelType.options[document.forms[0].sourceChannelType.options.length]= new Option(AgencyTypeArr[i][2] ,AgencyTypeArr[i][0] );
			    }
			    
			    //AgencyNameArr
			    
			    //for (i=0; i< AgencyNameArr.length; i++)
			    //{
			    	//alert("Agency Name 2nd index :"+AgencyNameArr[i][2]+"    Agency Name 1st Index : "+AgencyNameArr[i][0]);
				  	//document.forms[0].sourceChannelName.options[document.forms[0].sourceChannelName.options.length]= new Option(AgencyNameArr[i][2] ,AgencyNameArr[i][0] );
			    //}
			    
			    //abc
			  	if(sctype!="" && sctype!=null)
			  		document.forms[0].sourceChannelType.value = sctype;
			  	else
			  		document.forms[0].sourceChannelType.value =0;
			  	clickSrcAgencyType(document.forms[0].sourceChannelType);
			  	
			  	if(scname!="" && scname!=null)
			  		document.forms[0].sourceChannelName.value = scname;
			  	else
			  		document.forms[0].sourceChannelName.value = 0;
			  	    clickSrcAgency(document.forms[0].sourceChannelName);
			  	
			  	if(scagent!="" && scagent!=null)
			  		document.forms[0].sourceAgentName.value = scagent;
			  	else
			  		document.forms[0].sourceAgentName.value = 0;
			  	
			  	var loanStatusId="";
			  	<logic:notEmpty name="StaticInfo">
			  		<logic:equal name="entityId" value="1000000001">
				    	loanStatusId='<bean:write name="StaticInfo" property="loanStatusId"/>';
				    </logic:equal>
				    </logic:notEmpty>
			  	
			  	if(loanStatusId !='1000000001'||'Y'== '<bean:write name = "screenModes" property="viewMode" />')
				{
					document.forms[0].sourceChannelType.disabled=true;
					document.forms[0].sourceChannelName.disabled=true;
					document.forms[0].sourceAgentName.disabled=true;
				}
				else
				{
					document.forms[0].sourceChannelType.disabled=false;
					document.forms[0].sourceChannelName.disabled=false;
					document.forms[0].sourceAgentName.disabled=false;
				}
			  	
			  	
			  	 // noor start
		    var screenid=<%= request.getAttribute("screenId")%>
		    //alert(screenid)	
		    if(screenid=="1000000207")
		    {
		    //alert(screenid+"===>")	
		        document.getElementById("sanctionId").style.display = "none";
		        document.getElementById("camId").style.display = "inline-block";
		        document.getElementById("dogenerationId").style.display = "none";
		    }//  1.0.0.2.1 start by ravi
		    else if(screenid=="1000000086")
		      {
		      
		         <logic:equal name="entityId" value="1000000001">
			  		
		        <logic:empty name="StaticInfo" property="limitId" >
			  		document.getElementById("camId").style.display = "inline-block";
			  		document.getElementById("sanctionId").style.display = "inline-block";
		        	document.getElementById("dogenerationId").style.display = "none";
			 	</logic:empty>
			 	
			 	<logic:notEmpty name="StaticInfo" property="limitId">
			  		document.getElementById("camId").style.display = "none";
			  		document.getElementById("sanctionId").style.display = "none";
		        	document.getElementById("dogenerationId").style.display = "inline-block";
			 	</logic:notEmpty>
			 	</logic:equal>
            //  1.0.0.2.1 end by ravi
          }
 /* -------------------------------------nishant start regarding lease cam cr 1.0.0.0.6----------------------------------------------  */       
          <logic:notEmpty name = "StaticInfo">
          	<logic:equal name="entityId" value="1000000007">
          	/* 1.0.0.16 start  */
			// if('APPROVED'== '<bean:write name="StaticInfo" property="groupStatus"/>')
			// {
			 	getAssetCategory("N");
		   		document.getElementById("camId").style.display = "inline-block";
		   		document.getElementById("camSectionDivId").style.display = "inline-block";
		   		
		   		document.getElementById("cam_creditRatingId").disabled = false;
		   		document.getElementById("temp_cam_productId").disabled = true;
		   		document.getElementById("temp_cam_AssetCatId").disabled = true;
		   		document.getElementById("cam_maturityOfTransId").disabled = false;
		   		document.getElementById("cam_coporateGuaranteeId").disabled = false;
		   		
		   		document.getElementById("cam_CLfromParentId").disabled = false;
		   		document.getElementById("cam_MortgageId").disabled = false;
		   		document.getElementById("cam_securityDepositeId").disabled = false;
		   		document.getElementById("cam_othersId").disabled = false;
		   		
		   		document.getElementById("cam_recommandationId").disabled = false;
		   		document.getElementById("cam_recommandationToId").disabled = false;
		   	
		  	    //	1.0.0.15 start
				$('textarea[name="cam_recommandationTo"]').wrap('<span class="textarea-span" style="position: relative;float: left;width: 100%;"></span>');
				$('textarea[name="cam_recommandation"]').wrap('<span class="textarea-span" style="position: relative;float: left;width: 100%;"></span>');
				$('textarea[name="cam_others"]').wrap('<span class="textarea-span" style="position: relative;float: left;width: 100%;"></span>');
				$(".textarea-span").append('<span class="edit-textarea"></span>');
				 //	1.0.0.15 end  1.0.0.16 end
		   	// }
		   	// else
		   	// {
		   	 	//document.getElementById("camId").style.display = "";
		   	 	//document.getElementById("camSectionDivId").style.display = "block";
		   	// }
		   	 </logic:equal>
		 </logic:notEmpty> 
/* -------------------------------------nishant end regarding lease cam cr 1.0.0.0.6----------------------------------------------  */		 

   <logic:notEmpty name="strMsgForError">
			     var errorMsg="<bean:write name="strMsgForError"/>";
			     var arrayErrMsg= errorMsg.split("~");
			     var msg="";
			     for(var i=0;i<arrayErrMsg.length;i++)
			     {
			        msg=msg + arrayErrMsg[i]+"\n";
			     }
			       alert((msg).toUpperCase());
			     </logic:notEmpty>
       // 1.0.0.3.1 start
		<logic:notEmpty name="ajaxCall" >
	                  <logic:equal name="ajaxCall" value="N">
	                  disableAllElements();
	                  var screenName='<%= request.getParameter("screenName")%>';
	                  // 1.0.0.7.1 start
	                   $("#REFRESHBTN").show();   
		              $("#REFRESHBTN").html("<table width='100%' class='text_header'><tr class='text_header'><td width='33.3%'><b><left>"+screenName+"</left></b></td><td width='33.3%'></td><td width='33.3%' align='right'> <a href='javascript:refreshCustomerServiceInLos();' class='text_header' >REFRESH</a> </td></tr></table>"); 
		              // 1.0.0.7.1 end
	                  </logic:equal>
	                  </logic:notEmpty>
	                  // 1.0.0.3.1 start
	                  <logic:notEmpty name="entityId" >
	                 var temp_EntityId="<bean:write name="entityId"/>";
	                 
	                 if(temp_EntityId!="1000000006" && temp_EntityId!="1000000007" && temp_EntityId!="1000000008")
	                  { 
	                    document.getElementById("idHideDivForGroupLimit").style.display="block";
	                  }
	                  </logic:notEmpty>
	                  if(loc_staticInfo!=null && loc_staticInfo!="" && "1000000003"==JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ASSET_CATEGORY_ID)  //Add by 1.0.0.14
	              { 
					  //Start 1.0.0.15
					  if (document.getElementById("btnLOI")) {
						  document.getElementById("btnLOI").disabled = true;
					  }
					  if (document.getElementById("btnPO")) {
					  document.getElementById("btnPO").disabled = true;
					  }
					  //End 1.0.0.15
	                //Start 1.0.0.11
	             	 <logic:notEmpty name="PCUR_VENDOR_PO_DTLS">
	             	var vendorId=document.getElementById('vendorId').value;//1.0.0.13
	                 // Check each object in the list where IS_ASSET_VENDOR=Y and set GEN_COVERING_LETTER_LOI=N
	                 for (var i = 0; i < vendorLoiPoDtlList.length; i++) {
						 //Start 1.0.0.12
	                            var vendor = vendorLoiPoDtlList[i];

        if (vendor.IS_ASSET_VENDOR === 'Y') {
            if (vendor.GEN_COVERING_LETTER_LOI === 'Y' && document.getElementById("btnLOI")) {
                document.getElementById("btnLOI").disabled = false; //Start 1.0.0.15
            }
        }
        //1.0.0.13 start
        if (vendor.VENDOR_ID === vendorId  && vendor.GEN_COVERING_LETTER_PO === 'Y' && document.getElementById("btnPO")) {
            document.getElementById("btnPO").disabled = false;
        }
        else if(vendor.VENDOR_ID === vendorId  && vendor.GEN_COVERING_LETTER_PO === 'N' && document.getElementById("btnPO")) {
            document.getElementById("btnPO").disabled = true;
        }//1.0.0.13 end
	   }
	   //End 1.0.0.12
	              </logic:notEmpty>
	            //End 1.0.0.11
	              }    
			}
			
		
			
			
			
			
			
			
		 	
		 	function checkMandatory()
		 	{
		 	  <% if(("N").equals((String)request.getAttribute("CamFlag")))
       			{%>
       			 
		 		var creditStatus = document.forms[0].creditDecisionStatus.value;
		 		tempData.errorMessages="Errors:";
		 		
			 		for(var i=0;i<validationData.length;i++)
			   		{
			   			
			   			
			   			
			   			if(Number(creditStatus) == Number(validationData[i][3]))
			   			{			   				
			   				if(validationData[i][4]=="MANDATORY")
			   				{
			   					if(validationData[i][5]=="A")
			   					{
			   						
			   						try
			   						{
			   							name = validationData[i][1];
			   							validation = validationData[i][8];
									    message = validationData[i][9]
									    validate(document.forms[0].creditDecisionStatus,validation,message);
									}
			   						catch(err)
			   						{
			   							
			   						}
			   					}
			   				}
			   				
			   			}
			   			
			   		}
			   		/*Code added by sakib hassan on 16-jan-2012 due to some browser validation not work*/
			   		if(tempData.errorMessages=="Errors:")
			   		{
		   		 		validate(document.forms[0].creditDecisionStatus,"CMV","Decision Status");
		   		 		
		   		 	}
		   		 	/*End code on 16-jan-2012*/
		   		 	
					if(document.forms[0].creditDecisionStatus.value==1000000002)
					{
						validate(document.forms[0].creditReject,"CMV","Reject Code");
					}
		   		
		   		if(tempData.errorMessages=="Errors:")
					{
						return true;
					}
				else
				{
					return false;
				}
				<%
				}
				%>
		   	
		 	}
		 	
		
	function printCAM()
		{
			var t= '<bean:write name="losSessionInformationDTO" property="prospectNo"/>';
			var limtId='<bean:write name="losSessionInformationDTO" property="limitId"/>';
			 var screenid=<%= request.getAttribute("screenId")%>
		      var url="";
		    if(screenid=="1000000207")
		    {
		      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId="+screenid+"&actionId=1100106551&limitId="+limtId+"&limitFlag=Y&viewHeaderFlag=Y";//1.0.0.0.6
		                 
		    }else
		    {
		      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId=1000000062&actionId=1100106498&prospectCode="+t+"&viewHeaderFlag=Y";  //1.0.0.0.6  
		    }
			var self=window.open(url,"Reports","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
			
		}
/* -------------------------------------nishant start regarding lease cam cr 1.0.0.0.6----------------------------------------------  */		
	
	function printCAMforCustomerLimit()
	{ tempData.errorMessages="Errors:";
		   	
		if(!validateLeaseCAMreport())
		{
		  return;	
		}
		saveLeaseCamDtl();
		var url ="creditDecision.do?actionPerformed=leaseCAMsave";
	  	$.post(url, {
	  	  saveLeaseCamString : document.forms[0].saveCamString.value,
	  	  commentAndRecommends:document.forms[0].cam_recommandation.value//1.0.0.14
		  },
		function(data,status)
			{
			  		var jsonStr = JSON.parse(data);
			  		//console.log(jsonStr)
			  		if(jsonStr.status=="S")
		  			{
		  				var t= '<bean:write name="losSessionInformationDTO" property="prospectNo"/>';
						var limtId='<bean:write name="losSessionInformationDTO" property="limitId"/>';
					    var url="";
					   
					    url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId=1200108929&actionId=1200108929&limitId="+limtId+"&reportType=LeaseCAM&viewHeaderFlag=Y";  //1.0.0.0.6  
					    
						var self=window.open(url,"Reports","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
			
		  			}
			 }
		 );
		
	}	

 
 
 
 


/* -------------------------------------nishant end regarding lease cam cr 1.0.0.0.6----------------------------------------------  */
       // ravi start
       
       
   function generatePO()
		{
			var t= '<bean:write name="losSessionInformationDTO" property="prospectNo"/>';
			var limtId='<bean:write name="losSessionInformationDTO" property="limitId"/>';
			 var screenid=<%= request.getAttribute("screenId")%>
		      var url="";
		    if(screenid=="1000000207")
		    {
		      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId="+screenid+"&actionId=1100106551&limitId="+limtId+"&limitFlag=Y&viewHeaderFlag=Y";//1.0.0.0.6
		                 
		    }else
		    {
		    	//add by 1.0.0.0.3
		    	var vendorId=document.getElementById('vendorId').value;
		      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId=1200109103&actionId=1200109103&mode=R&actionName=PO_REPORT&viewHeaderFlag=Y&removeSession=Y&DSFlag="+dsFlag+"&vendorId="+vendorId+"&searchCriteria="; //1.0.0.0.6   
		    }//1200106732
		    //end by 1.0.0.0.3
			var self=window.open(url,"Reports","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
			 
		}
       
   /* 1.0.0.4 start*/ //1.0.0.5
   <%-- function generatePOServices()
	{
		var t= '<bean:write name="losSessionInformationDTO" property="prospectNo"/>';
		var limtId='<bean:write name="losSessionInformationDTO" property="limitId"/>';
		 var screenid=<%= request.getAttribute("screenId")%>
	      var url="";
	    if(screenid=="1000000207")
	    {
	      url =   "grfAction.do?actionPerformed=viewReportForProspect&screenId="+screenid+"&actionId=1100106551&limitId="+limtId+"&limitFlag=Y&viewHeaderFlag=Y";//1.0.0.0.6
	                 
	    }else
	    {
	    	//add by 1.0.0.0.3
	    	var vendorId=document.getElementById('vendorId').value;
	      	url =  	"grfAction.do?actionPerformed=viewReportForProspect&screenId=1200109146&actionId=1200109146&mode=R&actionName=PO_REPORT_SERVICES&viewHeaderFlag=Y&removeSession=Y&DSFlag=Y+&vendorId="+vendorId+"&searchCriteria="; //1.0.0.0.6   
	      
	    
	    }//1200106732
	    //end by 1.0.0.0.3
		var self=window.open(url,"Reports","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
		 
	} --%>
   /* 1.0.0.4 end*/
   
      
       
         function printDoGeneration()
         {
            var prospectId="<bean:write name="losSessionInformationDTO" property="prospectNo"/>";
            //var prospectId="LN0000000000222";
			window.open("grfAction.do?actionPerformed=getPrintCrDecisionReport&prospectId="+prospectId+"&viewHeaderFlag=Y","popState","titlebar=yes,scrollbars=yes,toolbar=no,maximize=yes,menubar=no,minimize=no,statusbar=no");
         }
       			
			function disableRejectCode()
			{
			
			//changed done by lalit garg required by puja mam on 16 apr 2012
		 if(document.forms[0].sEmpTypeCAM !=undefined && document.forms[0].sEmpTypeCAM.value != "")
		 {
			if(document.forms[0].sEmpTypeCAM.value=="SALARIED")
			 {
			    document.getElementById("sEmpTypeCAM").style.display = "block";
			    document.getElementById("emptype").style.display = "block";
			    document.getElementById("sEMIPersLoan").style.display = "block";
			    document.getElementById("perloan").style.display = "block";
			    document.getElementById("perloan1").style.display = "block";
			    document.getElementById("house").style.display = "block";
			    document.getElementById("house1").style.display = "block";
			    document.getElementById("house2").style.display = "block";
			    document.getElementById("sExpHL").style.display = "block";
			    document.getElementById("cl").style.display = "block";
			    document.getElementById("cl1").style.display = "block";
			    document.getElementById("sIncClbdFamily").style.display = "block";
			    
		
			   }
			   else  if(document.forms[0].sEmpTypeCAM.value=="Self Employed")
			   {
	            document.getElementById("sEmpTypeCAM").style.display = "none";
	            document.getElementById("emptype").style.display = "none";
			    document.getElementById("sEMIPersLoan").style.display = "none";
			    document.getElementById("perloan").style.display = "none";
			    document.getElementById("perloan1").style.display = "none";
			    document.getElementById("house").style.display = "none";
			    document.getElementById("house1").style.display = "none";
			    document.getElementById("house2").style.display = "none";
			    document.getElementById("sExpHL").style.display = "none";
			    document.getElementById("cl").style.display = "none";
			    document.getElementById("cl1").style.display = "none";
			    document.getElementById("sIncClbdFamily").style.display = "none";
			    }
			}
			  document.forms[0].sBusinessDate.value="<bean:write name ="llmSessionUserInformationDTO" property="businessDate"/>";
			  
			  <logic:notEmpty name ="StaticInfo">
			  		<logic:equal name="entityId" value="1000000001">
			  		document.forms[0].sAppDate.value='<bean:write name="StaticInfo" property="applicationDate"/>';
			 		</logic:equal>
			 </logic:notEmpty>
				
			  <% if(("N").equals((String)request.getAttribute("CamFlag")))
       			{%>
			  //document.forms[0].creditReject.value = 0;
			  //document.forms[0].creditReject.selectedIndex = 0;
				  <logic:notEmpty name="colCreditDecisionListDTOs">
				     <logic:iterate id="itecolCreditDecisionListDTOs"  name="colCreditDecisionListDTOs">		
							document.forms[0].decisionDateTime.value = '<bean:write name="itecolCreditDecisionListDTOs" property="decisionDateTime"/>';	
				     </logic:iterate>
				  </logic:notEmpty>
				  	 
			  if(document.forms[0].decisionDateTime.value=='')
			  {
			  	document.forms[0].decisionDateTime.value="<bean:write name ="llmSessionUserInformationDTO" property="businessDate"/>";
			  }
			  document.forms[0].creditReject.disabled = true;
			 
			  
			  <logic:notEmpty name ="StaticInfo">
			  		<logic:equal name="entityId" value="1000000001">
			  		       document.forms[0].sAppDate.value='<bean:write name="StaticInfo" property="applicationDate"/>';
			  		</logic:equal>
			  </logic:notEmpty>
			  
			  <%
			}
			   %>
			 
			   <logic:notEmpty name="entityId">
			   		<logic:equal name="entityId" value="1000000004">
			   			document.getElementById("loanDetailTable").disabled = true;		   			
			   			document.getElementById("additionalTermsAddBtn").disabled = true; 
			   			document.getElementById("verificationDetailsTable").disabled = true;
			   			document.getElementById("eligibilityCalculatorTable").disabled = true;
			   			document.getElementById("eligibleEMIcalculationTable").disabled = true;
			   			document.getElementById("CRReport1").style.display = 'none';
			   			document.getElementById("btnSanction").style.display = 'none';
			   			//document.getElementById("btnCAM").style.display = 'none';  // comment by ravi
			   			  
			   		</logic:equal>
			   </logic:notEmpty >
			   		   
			      <logic:notEmpty name="CREDITDECISSIONSTATUS">
						    <logic:equal name="CREDITDECISSIONSTATUS" value="Y">
						          document.getElementById("btnDoGeneration").disabled = false;		  						
							</logic:equal>
							<logic:notEqual name="CREDITDECISSIONSTATUS" value="Y">							
							      document.getElementById("btnDoGeneration").disabled = true;	
							</logic:notEqual>
				  </logic:notEmpty>
				  
				  
				  //start Hemant 1.0.0.7
				  <logic:notEmpty name="userType">
				  	
				  		<logic:notEqual name="userType"  value="MKT">
						  	document.getElementById("benAuthFlg_temp").disabled = true;
						  	document.getElementById("beneAuthExemptReasonId").disabled = true;
					  	</logic:notEqual>
				  	
					  	<logic:equal name="userType"  value="MKT">
					  		<logic:notEmpty name="staticInfoDtl">
									var productType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].PRODUCT;
									var entityType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ENTITY_TYPE;
								  if(productType != "FL" || entityType != "NON-INDIVIDUAL"){
								  	document.getElementById("benAuthFlg_temp").disabled = true;
								  	document.getElementById("beneAuthExemptReasonId").disabled = true;
								  }
					  		</logic:notEmpty>
				  		</logic:equal>
			  		
				  </logic:notEmpty>
				  //end Hemant 1.0.0.7
				  
				  //start 1.0.0.9
				  <logic:notEmpty name="userType">
				  	
			  		<logic:notEqual name="userType"  value="MKT">
					  	document.getElementById("leiFlag").disabled = true;
					  	document.getElementById("leiDetailReasonId").disabled = true;
				  	</logic:notEqual>
			  	
				  	<logic:equal name="userType"  value="MKT">
				  		<logic:notEmpty name="staticInfoDtl">
								var productType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].PRODUCT;
								var entityType = JSON.parse(loc_staticInfo).PC_STATIC_INFO_DATA[0].ENTITY_TYPE;
							  if(productType != "FL" || entityType != "NON-INDIVIDUAL"){
							  	document.getElementById("leiFlag").disabled = true;
							  	document.getElementById("leiDetailReasonId").disabled = true;
							  }
				  		</logic:notEmpty>
			  		</logic:equal>
		  		
			  </logic:notEmpty>
				  //end 1.0.0.9
				  
				  //start 1.0.0.24
				  <logic:notEmpty name="userType">
				  		<logic:notEqual name="userType" value="MKT">
				  			// non-MKT users: disable all editable MLA fields
				  			if(document.getElementById("mlaDate")) document.getElementById("mlaDate").disabled = true;
				  			if(document.getElementById("fixedProRataAmount")) document.getElementById("fixedProRataAmount").disabled = true;
				  			if(document.getElementById("mlaSpecialConditions")) document.getElementById("mlaSpecialConditions").disabled = true;
				  			if(document.getElementById("authorizedPersonLessee")) document.getElementById("authorizedPersonLessee").disabled = true;
				  			if(document.getElementById("authorizedPersonLessor")) document.getElementById("authorizedPersonLessor").disabled = true;
				  		</logic:notEqual>
				  		<logic:equal name="userType" value="MKT">
				  			// MKT user: MLA Date editable state driven by losConstants.properties key los.creditDecision.mlaDate.editable
				  			if(mlaDateEditable !== 'Y'){
				  				if(document.getElementById("mlaDate")) document.getElementById("mlaDate").disabled = true;
				  			}
				  		</logic:equal>
				  </logic:notEmpty>
				  //end 1.0.0.24
			  
			}
			/*End code on 16-01-2012*/
			
		var selected_rows = "";
	    var selected_rows_count = 0;
		 
			function checkbtnSection(){
			<logic:notEmpty name="llmSessionUserInformationDTO">
			<logic:equal name="llmSessionUserInformationDTO" property="userId" value="LPUSER1">
			 			
			  if(document.forms[0].actionbycrofficer1!=undefined){
			    if(document.forms[0].actionbycrofficer1.value="1000000004"){
			        document.getElementById("btnSanction").disabled=false;
                                document.getElementById("btnCAM").disabled=false; 
			    }
			  }
			</logic:equal>
			<logic:equal name="llmSessionUserInformationDTO" property="userId" value="LPUSER2">
			 			
			  if(document.forms[0].actionbycrofficer1!=undefined){
			    if(document.forms[0].actionbycrofficer1.value="1000000004"){
			        document.getElementById("btnSanction").disabled=false;
                                document.getElementById("btnCAM").disabled=false; 
			    }
			  }
			</logic:equal>
			</logic:notEmpty>
			}
			
			</script>
