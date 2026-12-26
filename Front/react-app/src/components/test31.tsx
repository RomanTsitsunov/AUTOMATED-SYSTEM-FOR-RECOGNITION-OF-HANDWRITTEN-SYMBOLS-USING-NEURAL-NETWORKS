import { useLoaderData } from "react-router-dom";

export function Test31() {
    const props: any = useLoaderData()
    console.log(props)
    const data1: string = props.data1
    return(
        <div>
            {data1}
        </div>
    )
}