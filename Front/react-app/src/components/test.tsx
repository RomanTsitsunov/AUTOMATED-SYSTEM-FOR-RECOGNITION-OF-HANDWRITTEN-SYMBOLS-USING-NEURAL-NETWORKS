import axios from "axios";
import { useState } from "react";
import { useLoaderData } from "react-router-dom";

// function setFile(filelist: FileList | null) {
//     if (filelist === null) {
//         return
//     }
//     file = filelist[0]
// }

export function Test() {
    async function train(event: React.MouseEvent, file: FileList | null) {
        let myData = new FormData();
        console.log(file);
        if (file != null && file[0].type === "image/png") {
            myData.append('my_file', file[0]);
        } else {
            return;
        }
        const response = await axios.post(`http://localhost:8080/train`, myData);
        setFiledata(response.data)
        console.log(myData);
        console.log(response.data);
    }

    async function test(event: React.MouseEvent, file: FileList | null) {
        let myData = new FormData();
        console.log(file);
        if (file != null && file[0].type === "text/csv") {
            myData.append('my_file', file[0]);
        } else {
            return;
        }
        const response = await axios.post(`http://localhost:8080/test`, myData);
        setFiledata(response.data)
        console.log(myData);
        console.log(response.data);
    }

    const [file, setFile] = useState<FileList | null>(null);
    const [filedata, setFiledata] = useState("");
    const data: any = useLoaderData()

    return(
        <div>
            <input type="file" multiple={false} onChange={event => setFile(event.target.files)}/>
            <button onClick={event => train(event, file)}>
                Обучить
            </button>
            <p>
                {filedata}
            </p>
            {data}
        </div>
    )
}