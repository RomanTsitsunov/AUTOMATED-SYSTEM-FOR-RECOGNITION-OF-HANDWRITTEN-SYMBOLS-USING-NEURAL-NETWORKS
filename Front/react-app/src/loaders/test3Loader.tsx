import axios from "axios";

export async function test3Loader() {
    const response = await axios.get("http://localhost:8080/test3")
    console.log(response.data.data1)
    const data1: string = response.data.data1
    const data2: string = response.data.data2
    return {data1, data2}
}