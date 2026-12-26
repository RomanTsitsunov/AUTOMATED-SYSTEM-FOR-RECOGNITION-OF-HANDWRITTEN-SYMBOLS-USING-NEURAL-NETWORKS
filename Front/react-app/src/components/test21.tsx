import { useLoaderData } from "react-router-dom";

export function Test21() {
    const data: any = useLoaderData()
    return(
        <div>
            {data}
        </div>
    )
}