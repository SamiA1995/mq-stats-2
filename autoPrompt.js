var object = document.getElementById('object');
var queue_manager = document.getElementById('queue_manager');
var host = document.getElementById('host');
var application = document.getElementById('application');
var app_id = document.getElementById('app_id');
var object_dl = document.getElementById('object_dl');
var queue_manager_dl = document.getElementById('queue_manager_dl');
var host_dl = document.getElementById('host_dl');
var application_dl = document.getElementById('application_dl');
var app_id_dl = document.getElementById('app_id_dl');
const auto_prompts = [];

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