// api.js
const BASE_URL = 'http://localhost:8110';

// Token ke saath request bhejne ka helper
async function apiGet(url) {
    const token = localStorage.getItem('token');
    const response = await axios.get(BASE_URL + url, {
        headers: {
            'Authorization': 'Bearer ' + token
        }
    });
    return response.data;
}

async function apiPost(url, data) {
    const token = localStorage.getItem('token');
    const response = await axios.post(BASE_URL + url, data, {
        headers: {
            'Authorization': 'Bearer ' + token,
            'Content-Type': 'application/json'
        }
    });
    return response.data;
}