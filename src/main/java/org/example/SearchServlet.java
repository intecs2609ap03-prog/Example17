package org.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import models.Jisho;
import models.JishoException;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		var searchText = request.getParameter("searchText");

		var searchResult = "";
		try {
			searchResult = Jisho.Search(searchText);
		}catch (JishoException e) {
			request.setAttribute("searchWord", searchText);
			var nextPage = "/searcherror.jsp";
			var dispatcher = request.getRequestDispatcher(nextPage);
			dispatcher.forward(request, response);
			return;
		}
		
		request.setAttribute("searchEn", searchText);
		request.setAttribute("searchJp", searchResult);
		var nextPage = "/resultsearch.jsp";
		var dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		return;
	}
}