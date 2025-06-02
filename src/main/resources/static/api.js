// const BASE_URL = "http://localhost:9090";
const BASE_URL = "http://http://121.131.81.35:10010";
async function fetchData(endpoint, method = 'GET', body = null) {
  const options = {
    method,
    headers: { 'Content-Type': 'application/json' },
  };
  if (body) options.body = JSON.stringify(body);
  const res = await fetch(BASE_URL + endpoint, options);
  if (!res.ok) throw new Error(await res.text());
  return res.json();
}