var object = document.getElementById('object');
var queue_manager = document.getElementById('queue_manager');
var host = document.getElementById('host');
var host_location = document.getElementById('host_location');
var platform = document.getElementById('platform');
var environment = document.getElementById('environment');
var application = document.getElementById('application');
var app_id = document.getElementById('app_id');
var object_type = document.getElementById('object_type');
var search_button = document.getElementById('search_button');
var csv_button = document.getElementById('csv_button');

var object_dl = document.getElementById('object_dl');
var queue_manager_dl = document.getElementById('queue_manager_dl');
var host_dl = document.getElementById('host_dl');
var application_dl = document.getElementById('application_dl');
var app_id_dl = document.getElementById('app_id_dl');
const auto_prompts = [];

var results_table = document.getElementById('results_table');
var alt_row = false;

function getResults(e) {
    $.getJSON( "http://localhost:8080/objectSearch", { object: object.value, queue_manager: queue_manager.value, host: host.value, 
        host_location: host_location.value, platform: platform.value, environment: environment.value, application: application.value,
        app_id: app_id.value, object_type: object_type.value } )
    .done(function( json ) {
        clearTable();
        for(var i = 0; i < json.length; i++) {
            displayResults(json[i].object, json[i].queue_manager, json[i].host, json[i].host_location, json[i].platform, json[i].environment,
            json[i].application, json[i].app_id, json[i].object_type, json[i].ip_address
            );
            stringToCSV(json[i].object, json[i].queue_manager, json[i].host, json[i].host_location, json[i].platform, json[i].environment,
            json[i].application, json[i].app_id, json[i].object_type
            );
        }
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
}

function displayResults(object, queue_manager, host, host_location, platform, environment, application, app_id, object_type, ip_address) {
    var tr = document.createElement('tr');

    var td2 = document.createElement('td');
    var a2 = document.createElement('a');
    var a2_text = document.createTextNode(queue_manager);
    a2.setAttribute("href", "http://" + ip_address + ":51450/MQ/" + queue_manager);
    a2.setAttribute("target", "_blank");
    a2.setAttribute("id", "td_link");
    a2.appendChild(a2_text);
    td2.appendChild(a2);
    tr.appendChild(td2);

    var split_object = object.split(" ");
    var target = "";
    if(split_object.length > 1 && split_object[0].substring(0,5) == "ALIAS") {
        target = split_object[1];
    }
    
    var td = document.createElement('td');
    var a3 = document.createElement('a');
    var a3_text = document.createTextNode(split_object[0]);
    a3.setAttribute("href", "http://" + ip_address + ":51450/MQ/" + queue_manager + "/" + split_object[0]);
    a3.setAttribute("target", "_blank");
    a3.setAttribute("id", "td_link");
    a3.appendChild(a3_text);
    td.appendChild(a3);
    tr.appendChild(td);

    var td9 = document.createElement('td');
    var td_text9 = document.createTextNode(object_type);
    td9.appendChild(td_text9);
    tr.appendChild(td9);

    var td10 = document.createElement('td');
    if(target != "") {
        var a4 = document.createElement('a');
        var a4_text = document.createTextNode(target);
        a4.setAttribute("href", "http://" + ip_address + ":51450/MQ/" + queue_manager + "/" + target);
        a4.setAttribute("target", "_blank");
        a4.setAttribute("id", "td_link");
        a4.appendChild(a4_text);
        td10.appendChild(a4);
    }
    tr.appendChild(td10);

    var td6 = document.createElement('td');
    var td_text6 = document.createTextNode(environment);
    td6.appendChild(td_text6);
    tr.appendChild(td6);

    var td5 = document.createElement('td');
    var td_text5 = document.createTextNode(platform);
    td5.appendChild(td_text5);
    tr.appendChild(td5);

    var cluster = "";
    if(split_object[0].substring(0,5) != "BT.CL") {
        var td11 = document.createElement('td');
        var td_text11 = document.createTextNode('-');
        td11.appendChild(td_text11);
        tr.appendChild(td11);

        var td12 = document.createElement('td');
        var td_text12 = document.createTextNode('-');
        td12.appendChild(td_text12);
        tr.appendChild(td12);
    } else {
        if(split_object.length > 1) {
            var td11 = document.createElement('td');
            var td_text11 = document.createTextNode(split_object[1]);
            td11.appendChild(td_text11);
            tr.appendChild(td11);

            var td12 = document.createElement('td');
            var td_text12 = document.createTextNode('-');
            td12.appendChild(td_text12);
            tr.appendChild(td12);
        } else {
            var td11 = document.createElement('td');
            var td_text11 = document.createTextNode('-');
            td11.appendChild(td_text11);
            tr.appendChild(td11);

            var td12 = document.createElement('td');
            var td_text12 = document.createTextNode(split_object[0].substring(0, 14));
            td12.appendChild(td_text12);
            tr.appendChild(td12);
        }
    }

    var td8 = document.createElement('td');
    var td_text8 = document.createTextNode(app_id);
    td8.appendChild(td_text8);
    tr.appendChild(td8);

    var td7 = document.createElement('td');
    var td_text7 = document.createTextNode(application);
    td7.appendChild(td_text7);
    tr.appendChild(td7);

    var td3 = document.createElement('td');
    var a = document.createElement('a');
    var a_text = document.createTextNode(host);
    a.setAttribute("href", "http://" + ip_address + ":51450");
    a.setAttribute("target", "_blank");
    a.setAttribute("id", "td_link");
    a.appendChild(a_text);
    td3.appendChild(a);
    tr.appendChild(td3);

    var td4 = document.createElement('td');
    var td_text4 = document.createTextNode(host_location);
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

var csv_data = "Object Type,Object,Target,Queue Manager,Host,Location,Platform,Environment,Application,APP ID" + "\n";
function stringToCSV(object, queue_manager, host, host_location, platform, environment, application, app_id, object_type) {
    var split_object = object.split(" ");
    var target = "";
    if(split_object.length > 1) {
        target = split_object[1];
    }

    csv_data += object_type + "," 
    + split_object[0] + "," 
    + target + "," 
    + queue_manager + "," 
    + host + "," 
    + host_location + "," 
    + platform + ","
    + environment + ","
    + application + ","
    + app_id + "\n";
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
    csv_data = "Object Type,Object,Target,Queue Manager,Host,Location,Platform,Environment,Application,APP ID" + "\n";
}

csv_button.addEventListener('click', function(e) {
    downloadCSV(e);
}, false);

object.addEventListener('keyup', function(e) {
    $.getJSON( "http://localhost:8080/autoPrompt", { search: object.value, search_type: "object_search" } )
    .done(function( json ) {
        for(var i = 0; i < json.length; i++) {
            auto_prompts[i] = json[i].result;
        }
        addOptions(auto_prompts, object_dl);
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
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

host.addEventListener('keyup', function(e) {
    $.getJSON( "http://localhost:8080/autoPrompt", { search: host.value, search_type: "host_search" } )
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