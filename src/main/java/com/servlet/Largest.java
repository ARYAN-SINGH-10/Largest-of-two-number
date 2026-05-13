package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Largest")
public class Largest extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");

		PrintWriter out = response.getWriter();

		int n1 = Integer.parseInt(request.getParameter("n1"));
		int n2 = Integer.parseInt(request.getParameter("n2"));

		String result = "";

		if (n1 > n2) {
			result = "Largest Number is : " + n1;
		}
		else if (n1 == n2) {
			result = "Both Numbers are Equal";
		}
		else {
			result = "Largest Number is : " + n2;
		}

		out.println("<!DOCTYPE html>");
		out.println("<html>");
		out.println("<head>");
		out.println("<title>Result</title>");

		out.println("<style>");

		out.println("body{");
		out.println("margin:0;");
		out.println("padding:0;");
		out.println("font-family:Arial,sans-serif;");
		out.println("background:linear-gradient(to right,#43e97b,#38f9d7);");
		out.println("height:100vh;");
		out.println("display:flex;");
		out.println("justify-content:center;");
		out.println("align-items:center;");
		out.println("}");

		out.println(".result-box{");
		out.println("background:white;");
		out.println("padding:40px;");
		out.println("border-radius:15px;");
		out.println("box-shadow:0 0 15px rgba(0,0,0,0.2);");
		out.println("text-align:center;");
		out.println("width:350px;");
		out.println("}");

		out.println("h1{");
		out.println("color:#333;");
		out.println("margin-bottom:20px;");
		out.println("}");

		out.println("a{");
		out.println("text-decoration:none;");
		out.println("background:#28a745;");
		out.println("color:white;");
		out.println("padding:12px 20px;");
		out.println("border-radius:8px;");
		out.println("font-size:16px;");
		out.println("}");

		out.println("a:hover{");
		out.println("background:#1e7e34;");
		out.println("}");

		out.println("</style>");

		out.println("</head>");

		out.println("<body>");

		out.println("<div class='result-box'>");

		out.println("<h1>" + result + "</h1>");

		out.println("<a href='index.html'>Try Again</a>");

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");
	}
}