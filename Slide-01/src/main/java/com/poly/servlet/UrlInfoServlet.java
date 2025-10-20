package com.poly.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/poly/urlinfo")
public class UrlInfoServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String URL=  req.getRequestURL().toString();
		String URI= req.getRequestURI();
		String queryString= req.getQueryString();
		String servletPath= req.getServletPath();
		String contextPath= req.getContextPath();
		String pathInfo= req.getPathInfo();
		String method= req.getMethod();
		
		resp.getWriter().print("<p> URL:</p>");
		resp.getWriter().println(URL);
		
		resp.getWriter().print("<p> URI:</p>");
		resp.getWriter().println(URI);
		
		resp.getWriter().print("<p> QueryString:</p>");
		resp.getWriter().println(queryString);
		
		resp.getWriter().print("<p> ServletPath:</p>");
		resp.getWriter().println(servletPath);
		
		resp.getWriter().print("<p> ContextPath:</p>");
		resp.getWriter().println(contextPath);

		resp.getWriter().print("<p> PathInfo:</p>");
		resp.getWriter().println(pathInfo);
		
		resp.getWriter().print("<p> Method:</p>");
		resp.getWriter().println(method);
		
		
		
	}

}
