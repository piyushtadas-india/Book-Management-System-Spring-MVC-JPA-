<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>book</title>
    
    <style>
        body {
            
            font-family: Arial;
        }

        .container {
            width: 500px;
            height: 250px;
            margin: 100px auto;
            background-color: #e6e6e6;
             box-shadow: 2px 2px 10px gray;
            text-align: center;
            padding-top: 60px;
			background-color: yellow;
        }

        input[type="text"] {
            padding: 8px;
            width: 200px;
        }

        .btn {
            margin-top: 20px;
            padding: 8px 20px;
            background-color: gray;
            color: red;
            border: none;
            font-weight: bold;
            cursor: pointer;
        }

        .btn:hover {
            background-color: darkgray;
        }
    </style>
</head>

<body>

<div class="container">
    <form action="search">
        <p> ${msg} </p>
		
		<label><b>Enter Book ID :</b></label>
        
		<input type="text" name="id" 
		placeholder="Enter Book ID" required/>
       
		 <br>
        <button type="submit" 
		class="btn">Search</button>
    </form>
	
	Book ID     -> ${book.id} <br>
	Book Name   -> ${book.name}<br>
	Book Price  -> ${book.price}<br>
	Book QTY    -> ${book.qty}<br>
	
	
</div>

</body>
</html>