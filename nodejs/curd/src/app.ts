import express from "express" ;

const app = express() ;

app.get("/" , (req , res ) => {

    res.json({
        message : "This is working"
    })

})


export default app ;
