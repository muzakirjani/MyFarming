jQuery(document).ready(function($){
		$.noConflict();
		new DataTable('#summary');
		$('.datatable').dataTable({
			"sPaginationType": "bs_four_button",
		});
		$('.datatable').each(
			function() {
				var datatable = $(this);
				// SEARCH - Add the placeholder for Search and Turn this into in-line form control
				var search_input = datatable.closest(
					'.dataTables_wrapper').find(
						'div[id$=_filter] input');
				search_input.attr('placeholder', 'Search');
				search_input.addClass('form-control input-sm');
				// LENGTH - Inline-Form control
				var length_sel = datatable.closest(
					'.dataTables_wrapper').find(
						'div[id$=_length] select');
				length_sel.addClass('form-control input-sm');
			});
			
			//date,fromDate,toDate onChange event
			$('#filterBy').on('change', function() {
					var selectedValue = $(this).val();
					if (selectedValue === 'date') {
						$('#div_date').show();
						$('#div_fromDate').hide();
						$('#div_toDate').hide();
						$('#fromDate').val('');
						$('#toDate').val('');
					} else if (selectedValue === 'range') {
						$('#div_date').hide();
						$('#div_fromDate').show();
						$('#div_toDate').show();
						$('#date').val('');
					} else {
						$('#div_date').hide();
						$('#div_fromDate').hide();
						$('#div_toDate').hide();
					}
				});
				

	//date,fromDate,toDate onChange event
	/*$('#search').click(function() {
		$('#note').show();

	});*/

				/*$('#reset').click(function() {
				      // Reset the form
				      $('#myForm')[0].reset();
				  });*/
	});

/*$(document).ready(function() {
	$('[data-toggle="tooltip"]').tooltip();
});*/

function customSearch() {
	var x = document.getElementById("customSearch");
	if (x.style.display === "none") {
		$('#customSearch').show();
		$('#searchNote').show();
		$('#banner').hide();
	}else{
		$('#customSearch').hide();
		$('#searchNote').hide();
		$('#banner').show();
	}
}

function viewList() {
	var x = document.getElementById("list");
	if (x.style.display === "none") {
		$('#list').show();
		$('#grid').hide();
	}
}

function viewGrid() {
	var x = document.getElementById("grid");
	if (x.style.display === "none") {
		$('#list').hide();
		$('#grid').show();
	}
}

function getSummary(menuUid, subMenuUid, curElem) {
	alert("method:: " + subMenuUid);

	$.ajax({
		url: "/farming/app/v1/" + menuUid + "/submenus/" + subMenuUid,
		context: document.body,
		type: "GET",
		dataType: "Html",
		success: function(responseText) {
			//closingModal(curElem);
			//window.location.reload();
		}
	});
}

function getDetails(refId, method, curElem) {

	var jqOld = jQuery.noConflict();
	var action = jqOld(curElem).attr("data-action");
	jqOld.ajax({
		url: "/svnreport" + method + "?id=" + refId,
		context: document.body,
		dataType: "Html",
		data: {
			"refId": refId,
			"editAction": action
		},
		type: "GET",
		success: function(responseText) {
			jqOld(".modal-body").html(action);
			jqOld("#myModal").modal('show');
		}
	});
}
