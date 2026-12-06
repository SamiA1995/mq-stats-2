var host = document.getElementById('host');
var ip_address = document.getElementById('ip_address');
var host_location = document.getElementById('host_location');
var platform = document.getElementById('platform');
var environment = document.getElementById('environment');
var search_button = document.getElementById('search_button');

var results_table = document.getElementById('results_table');
var alt_row = false;

function getResults(e) {
    $.getJSON( "http://localhost:8080/hostSearch", { host: host.value, host_location: host_location.value, platform: platform.value, ip_address: ip_address.value,
        environment: environment.value } )
    .done(function( json ) {
        clearTable();
        for(var i = 0; i < json.length; i++) {
            displayResults(json[i].host, json[i].ip_address, json[i].number_queue_manager, json[i].environment, json[i].platform,
            json[i].location
            );
        }
    })
    .fail(function( jqxhr, textStatus, error ) {
        var err = textStatus + ", " + error;
        console.log( "Request Failed: " + err );
    });
}

function displayResults(host, ip_address, number_queue_manager, environment, platform, location) {
    var tr = document.createElement('tr');

    var td = document.createElement('td');
    var td_text = document.createTextNode(host);
    td.appendChild(td_text);
    tr.appendChild(td);

    var td2 = document.createElement('td');
    var td_text2 = document.createTextNode(ip_address);
    td2.appendChild(td_text2);
    tr.appendChild(td2);

    var td3 = document.createElement('td');
    var td_text3 = document.createTextNode(number_queue_manager);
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

    var td6 = document.createElement('td');
    var td_text6 = document.createTextNode(location);
    td6.appendChild(td_text6);
    tr.appendChild(td6);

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