package br.edu.ifcvideira.DAOs;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.edu.ifcvideira.beans.Fornecedor;
import br.edu.ifcvideira.utils.Conexao;

public class FornecedorDao { 
	//cliente cl = objeto da classe bean
		public void cadastrarFornecedor(Fornecedor forn) throws SQLException, Exception{
			try{//se atntar aq, montar certo e executar certo
				String sql = "INSERT INTO fornecedor (cdendereco, nmfornecedor, emailforn, telefoneforn) VALUES (?,?,?,?)";
				java.sql.PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
				sqlPrep.setInt(1, forn.getCdendereco());
				sqlPrep.setString(2, forn.getNmfornecedor());
				sqlPrep.setString(3, forn.getEmailforn());
				sqlPrep.setString(4, forn.getTelefoneforn());
				sqlPrep.execute();
				
			} catch(SQLException e) {
				JOptionPane.showMessageDialog(null,e.getMessage());
				
			} catch(Exception e) {
				JOptionPane.showMessageDialog(null,e.getMessage());
			}
		}

		public void alterarFornecedor(Fornecedor forn) throws Exception {
			try{
				String sql = "UPDATE fornecedor SET cdendereco=?, nmfornecedor=?, emailforn=?, telefoneforn=? WHERE cdfornecedor=?";
				PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
				sqlPrep.setInt(1, forn.getCdendereco());
				sqlPrep.setString(2, forn.getNmfornecedor());
				sqlPrep.setString(3, forn.getEmailforn());
				sqlPrep.setString(4, forn.getTelefoneforn());
				sqlPrep.setInt(5, forn.getCdfornecedor());
				sqlPrep.execute();
			}catch(Exception e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
		}

		public void deletarFornecedor(Fornecedor forn) throws Exception{
			try{
				String sql = "DELETE FROM fornecedor WHERE cdfornecedor=?";
				PreparedStatement sqlPrep = (PreparedStatement) Conexao.conectar().prepareStatement(sql);
				sqlPrep.setInt(1, forn.getCdfornecedor());
				sqlPrep.execute();
			} catch (SQLException e){
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
		}
		
		public List<Object> buscarTodos() throws SQLException, Exception{
			List<Object> fornecedor = new ArrayList<Object>();
			try {
				String sql = "SELECT * FROM fornecedor";
				java.sql.Statement state = Conexao.conectar().createStatement();
				ResultSet rs = state.executeQuery(sql);
				
				while (rs.next())
				{//retorno do banco sempre é string. Independente se for outro tipo des dado
					Object[] linha = {rs.getString(1), rs.getString(5), rs.getString(2), rs.getString(3), rs.getString(4)};
					fornecedor.add(linha);
				}
				state.close();
				
			} catch (Exception e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
			}
			return fornecedor;
		}
		
		public int retornarProximoCodigoFornecedor() throws Exception {
			try{
				String sql ="SELECT MAX(cdfornecedor)+1 AS cdfornecedor FROM fornecedor";
				PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
				ResultSet rs = sqlPrep.executeQuery();
				if (rs.next()){
					return rs.getInt("cdfornecedor");
				}else{
					return 1;
				}
			} catch(Exception e) {
				JOptionPane.showMessageDialog(null, e.getMessage());
				return 1;
			}
		}
	}

