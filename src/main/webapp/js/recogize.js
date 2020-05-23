/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

function recongize(id) {

    const fetch = require('node-fetch');
    const FormData = require('form-data');
    const fs = require('fs');

    let image_path = '/path/to/'+ id + '.png';
    let body = new FormData();
    body.append('upload', fs.createReadStream(image_path));
    // Or body.append('upload', base64Image);
    body.append('regions', 'us'); // Change to your country
    fetch("https://api.platerecognizer.com/v1/plate-reader/", {
            method: 'POST',
            headers: {
                "Authorization": "58fef076cacb0fce0af01e924cc90b0541d1172d"
            },
            body: body
        }).then(res => res.json())
        .then(json => console.log(json))
        .catch((err) => {
            console.log(err);
        });
}