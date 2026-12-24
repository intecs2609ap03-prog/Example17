<%@ page language="java" 
		 contentType="text/html; charset=UTF-8"
    	 pageEncoding="UTF-8"%>
    	 
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Document</title>
        <style>
            :root {
                --primary-background: #121214;
			    --primary-text: #ededed;
			    --secondary-background: #1a1a1e;
			    --secondary-text: #9ba1a6;
			    --card-background: rgba(39, 39, 46, 0.85);
			    --card-border: rgba(255, 255, 255, 0.1);
            }

            body {
                background-color: var(--primary-background);
                color: var(--primary-text);
            }

            .card {
                background-color: var(--card-background);
			    border: 1px solid var(--card-border);
			    border-radius: 12px;
			    backdrop-filter: blur(12px);
			    padding: 24px;
			    margin: 20px;
            }

            .large-content {
                text-align: center; 
                margin-top: 150px; 
                font-size: 100px;
                padding: 50px;
            }
        </style>
    </head>

    <body>
        <div class="card">
            <h1>英和辞典</h1>
            <hr>
            <form action="<%= request.getContextPath() + "/SearchServlet" %>" method="get">
            	<h2>単語検索</h2>
            	英単語 : <input type="text" name="searchText"> <input type="submit" value="検索">
            </form>
            <hr>
            <form action="<%= request.getContextPath() + "/RegisterServlet" %>" method="get">
            	<h2>単語登録</h2>
            	英単語 : <input type="text" name="enText"> 日本語 : <input type="text" name="jpText"> <input type="submit" value="検索">
            </form>
        </div>
    </body>
</html>
