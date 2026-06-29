package servlet;

import conexion.ConexionBD;

import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

@Override
protected void doPost(
HttpServletRequest request,
HttpServletResponse response
)
throws ServletException, IOException {

String usuario =
request.getParameter("usuario");

String clave =
request.getParameter("clave");

try {

ConexionBD cn =
new ConexionBD();

Connection con =
cn.conectar();

String sql =
"SELECT * FROM usuarios WHERE usuario=? AND clave=?";

PreparedStatement ps =
con.prepareStatement(sql);

ps.setString(1, usuario);

ps.setString(2, clave);

ResultSet rs =
ps.executeQuery();

if(rs.next()){

response.getWriter()
.print("Autenticacion satisfactoria");

}
else{

response.getWriter()
.print("Error en autenticacion");

}

}
catch(Exception e){

response.getWriter()
.print(e);

}

}

}