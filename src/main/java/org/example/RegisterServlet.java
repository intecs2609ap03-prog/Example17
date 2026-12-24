package org.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import models.Jisho;
import models.JishoException;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		var en = request.getParameter("enText");
		var jp = request.getParameter("jpText");
		
		try {
			Jisho.Register(en, jp);
		}catch(JishoException e) {
			request.setAttribute("registerEn", en);
			var nextPage = "/registererror.jsp";
			var dispatcher = request.getRequestDispatcher(nextPage);
			dispatcher.forward(request, response);
			return;
		}
		
		request.setAttribute("registerEn", en);
		request.setAttribute("registerJp", jp);
		var nextPage = "/resultresister.jsp";
		var dispatcher = request.getRequestDispatcher(nextPage);
		dispatcher.forward(request, response);
		return;
	}
}