import axios from "axios";

export async function test22Loader() {
    const response = await axios.get("http://localhost:8080/test22")
    return response.data
}