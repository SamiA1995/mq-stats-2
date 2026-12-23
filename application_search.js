var application = document.getElementById('application');
var app_id = document.getElementById('app_id');
var line_of_business = document.getElementById('line_of_business');

var application_dl = document.getElementById('application_dl');
var app_id_dl = document.getElementById('app_id_dl');
const auto_prompts = [];

var results_table = document.getElementById('results_table');
var alt_row = false;

function getResults(e) {
    $.getJSON( "http://localhost:8080/applicationSearch", { application: application.value, app_id: app_id.value, line_of_business: line_of_business.value } )
    .done(function( json ) {
        clearTable();
        for(var i = 0; i < json.length; i++) {
            displayResults(json[i].name, json[i].app_id, json[i].component_name, json[i].line_of_business);
            stringToCSV(json[i].name, json[i].app_id, json[i].component_name, json[i].line_of_business);
        }
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
}

function displayResults(name, app_id, component_name, line_of_business) {
    var tr = document.createElement('tr');

    var td = document.createElement('td');
    var td_text = document.createTextNode(name);
    td.appendChild(td_text);
    tr.appendChild(td);

    var td2 = document.createElement('td');
    var td_text2 = document.createTextNode(app_id);
    td2.appendChild(td_text2);
    tr.appendChild(td2);

    var td3 = document.createElement('td');
    var td_text3 = document.createTextNode(line_of_business);
    td3.appendChild(td_text3);
    tr.appendChild(td3);

    var td4 = document.createElement('td');
    var td_text4 = document.createTextNode(component_name);
    td4.appendChild(td_text4);
    tr.appendChild(td4);

    if(alt_row) {
        tr.classList.add("alt_row");
    }
    alt_row = !alt_row;

    results_table.appendChild(tr);
}

search_button.addEventListener('click', function(e) {
    getResults(e);
}, false);

function clearTable() {
    var count = results_table.childElementCount;
    for(var i = 0; i < count-1; i++) {
        var table_row = results_table.firstChild.nextSibling.nextSibling;
        results_table.removeChild(table_row);
    }
}

var csv_data = "Application,APP ID,Line of Business,Component Name" + "\n";
function stringToCSV(name, app_id, component_name, line_of_business) {
    csv_data += name + "," 
    + app_id + "," 
    + component_name + "," 
    + line_of_business + "\n";
}

function downloadCSV() {
    const a = document.createElement('a');
    const myBlob = new Blob([csv_data], {type: "text/csv"});
    const url = window.URL.createObjectURL(myBlob);
    a.href = url;
    a.download = 'results.csv';

    a.style.display = "none";
    document.body.append(a);
    a.click();
    a.remove();
    window.URL.revokeObjectURL(url);
    csv_data = "Application,APP ID,Line of Business,Component Name" + "\n";
}

csv_button.addEventListener('click', function(e) {
    downloadCSV(e);
}, false);

application.addEventListener('keyup', function(e) {
    $.getJSON( "http://localhost:8080/autoPrompt", { search: application.value, search_type: "application_search" } )
    .done(function( json ) {
        for(var i = 0; i < json.length; i++) {
            auto_prompts[i] = json[i].result;
        }
        addOptions(auto_prompts, application_dl);
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
}, false);

app_id.addEventListener('keyup', function(e) {
    $.getJSON( "http://localhost:8080/autoPrompt", { search: app_id.value, search_type: "app_id_search" } )
    .done(function( json ) {
        for(var i = 0; i < json.length; i++) {
            auto_prompts[i] = json[i].result;
        }
        addOptions(auto_prompts, app_id_dl);
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
}, false);

function addOptions(auto_prompts, dl) {
    clearOptions(dl);

    for(var i = 0; i < auto_prompts.length; i++) {
        var option = document.createElement('option');
        var option_text = document.createTextNode(auto_prompts[i]);
        option.appendChild(option_text);
        dl.appendChild(option);
    }
}

function clearOptions(dl) {
    const auto_prompts = [];
    var count = dl.childElementCount;
    for(var i = 0; i < count; i++) {
        var option = dl.firstChild;
        dl.removeChild(option);
    }
}