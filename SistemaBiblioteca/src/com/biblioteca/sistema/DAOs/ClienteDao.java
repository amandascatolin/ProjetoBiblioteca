package br.edu.ifcvideira.DAOs;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.edu.ifcvideira.beans.Cliente;
import br.edu.ifcvideira.utils.Conexao;

public class ClienteDao { 
	//cliente cl = objeto da classe bean
		public void cadastrarCliente(Cliente cl) throws SQLException, Exception{
			try{//se atntar aq, montar certo e executar certo
				String sql = "INSERT INTO cliente (cpfcliente, cdendereco, nmcliente, emailcliente) VALUES (?,?,?,?)";
				java.sql.PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
				sqlPrep.setString(1, cl.getCpf());
				sqlPrep.setInt(2, cl.getCdendereco());
				sqlPrep.setString(3, cl.getNmcliente());
				sqlPrep.setString(4, cl.getEmailcliente());
				sqlPrep.execute();
				
			} catch(SQLException e) {
				JOptionPane.showMessageDialog(null,e.getMessage());
				
			} catch(Exception e) {
				JOptionPane.showMessageDialog(null,e.getMessage());
			}
		}

		public void alterarCliente(Cliente cl) throws Exception {
			try{
				String sql = "UPDATE cliente SET cpfcliente=?, cdendereco=?, nmcliente=?, emailcliente=? WHERE cdcliente=?";
				PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
				sqlPrep.setString(1, cl.getCpf());
				sqlPrep.setInt(2, cl.getCdendereco());
				sqlPrep.setString(3, cl.getNmcliente());
				sqlPrep.setString(4, cl.getEmailcliente());
				sqlPrep.setInt(5, cl.getCdcliente());
				sqlPrep.execute();
			}catch(Exception e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
		}

		public void deletarCliente(Cliente cl) throws Exception{
			try{
				String sql = "DELETE FROM cliente WHERE cdcliente=?";
				PreparedStatement sqlPrep = (PreparedStatement) Conexao.conectar().prepareStatement(sql);
				sqlPrep.setInt(1, cl.getCdcliente());
				sqlPrep.execute();
			} catch (SQLException e){
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
		}
		
		public List<Object> buscarTodos() throws SQLException, Exception{
			List<Object> cliente = new ArrayList<Object>();
			try {
				String sql = "SELECT * FROM cliente";
				java.sql.Statement state = Conexao.conectar().createStatement();
				ResultSet rs = state.executeQuery(sql);
				
				while (rs.next())
				{//retorno do banco sempre é string. Independente se for outro tipo des dado
					Object[] linha = {rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)};
					cliente.add(linha);
				}
				state.close();
				
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
			return cliente;
		}
		
		public int retornarProximoCodigoCliente() throws Exception {
			try{
				String sql ="SELECT MAX(cdcliente)+1 AS cdcliente FROM cliente ";
				PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
				ResultSet rs = sqlPrep.executeQuery();
				if (rs.next()){
					return rs.getInt("cdcliente");
				}else{
					return 1;
				}
			} catch(Exception e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
				return 1;
			}
		}
	}

