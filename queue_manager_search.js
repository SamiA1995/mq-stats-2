var queue_manager = document.getElementById('queue_manager');
var host_name = document.getElementById('host_name');
var host_location = document.getElementById('host_location');
var environment = document.getElementById('environment');
var platform = document.getElementById('platform');
var search_button = document.getElementById('search_button');

var queue_manager_dl = document.getElementById('queue_manager_dl');
var host_dl = document.getElementById('host_dl');
const auto_prompts = [];

var results_table = document.getElementById('results_table');
var alt_row = false;

function getResults(e) {
    $.getJSON( "http://localhost:8080/queueManagerSearch", { queue_manager: queue_manager.value, host_name: host_name.value, host_location: host_location.value, environment: environment.value,
        platform: platform.value } )
    .done(function( json ) {
        clearTable();
        for(var i = 0; i < json.length; i++) {
            displayResults(json[i].queue_manager, json[i].host_name, json[i].host_location, json[i].environment, json[i].platform, json[i].ip_address
            );
            stringToCSV(json[i].queue_manager, json[i].host_name, json[i].host_location, json[i].environment, json[i].platform
            );
        }
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
}

function displayResults(queue_manager, host_name, host_location, environment, platform, ip_address) {
    var tr = document.createElement('tr');

    var td = document.createElement('td');
    var a2 = document.createElement('a');
    var a2_text = document.createTextNode(queue_manager);
    a2.setAttribute("href", "http://" + ip_address + ":51450/MQ/" + queue_manager);
    a2.setAttribute("target", "_blank");
    a2.setAttribute("id", "td_link");
    a2.appendChild(a2_text);
    td.appendChild(a2);
    tr.appendChild(td);

    var td2 = document.createElement('td');
    var a = document.createElement('a');
    var a_text = document.createTextNode(host_name);
    a.setAttribute("href", "http://" + ip_address + ":51450");
    a.setAttribute("target", "_blank");
    a.setAttribute("id", "td_link");
    a.appendChild(a_text);
    td2.appendChild(a);
    tr.appendChild(td2);

    var td3 = document.createElement('td');
    var td_text3 = document.createTextNode(host_location);
    td3.appendChild(td_text3);
    tr.appendChild(td3);

    var td4 = document.createElement('td');
    var td_text4 = document.createTextNode(environment);
    td4.appendChild(td_text4);
    tr.appendChild(td4);

    var td5 = document.createElement('td');
    var td_text5 = document.createTextNode(platform);
    td5.appendChild(td_text5);
    tr.appendChild(td5);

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

var csv_data = "Queue Manager,Host,Location,Environment,Platform" + "\n";
function stringToCSV(queue_manager, host, host_location, environment, platform) {
    csv_data += queue_manager + "," 
    + host + "," 
    + host_location + "," 
    + environment + "," 
    + platform + "\n";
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
    csv_data = "Queue Manager,Host,Location,Environment,Platform" + "\n";
}

csv_button.addEventListener('click', function(e) {
    downloadCSV(e);
}, false);

queue_manager.addEventListener('keyup', function(e) {
    $.getJSON( "http://localhost:8080/autoPrompt", { search: queue_manager.value, search_type: "queue_manager_search" } )
    .done(function( json ) {
        for(var i = 0; i < json.length; i++) {
            auto_prompts[i] = json[i].result;
        }
        addOptions(auto_prompts, queue_manager_dl);
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
}, false);

host_name.addEventListener('keyup', function(e) {
    $.getJSON( "http://localhost:8080/autoPrompt", { search: host_name.value, search_type: "host_search" } )
    .done(function( json ) {
        for(var i = 0; i < json.length; i++) {
            auto_prompts[i] = json[i].result;
        }
        addOptions(auto_prompts, host_dl);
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