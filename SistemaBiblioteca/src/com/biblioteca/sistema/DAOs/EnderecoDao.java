package br.edu.ifcvideira.DAOs;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.edu.ifcvideira.beans.Endereco;
import br.edu.ifcvideira.utils.Conexao;

public class EnderecoDao {
		//cliente cl = objeto da classe bean
			public void cadastrarEndereco(Endereco end) throws SQLException, Exception{
				try{//se atntar aq, montar certo e executar certo
					String sql = "INSERT INTO endereco (ruaend, numcsend, estadoend, cidadeend) VALUES (?,?,?,?)";
					java.sql.PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
					sqlPrep.setString(1, end.getRuaend());
					sqlPrep.setInt(2, end.getNumcsend());
					sqlPrep.setString(3, end.getEstadoend());
					sqlPrep.setString(4, end.getCidadeend());
					sqlPrep.execute();
					
				} catch(SQLException e) {
					JOptionPane.showMessageDialog(null,e.getMessage());
					
				} catch(Exception e) {
					JOptionPane.showMessageDialog(null,e.getMessage());
				}
			}

			public void alterarEndereco(Endereco end) throws Exception {
				try{
					String sql = "UPDATE endereco SET ruaend=?, numcsend=?, estadoend=?, cidadeend=? WHERE cdendereco=?";
					PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
					sqlPrep.setString(1, end.getRuaend());
					sqlPrep.setInt(2, end.getNumcsend());
					sqlPrep.setString(3, end.getEstadoend());
					sqlPrep.setString(4, end.getCidadeend());
					sqlPrep.setInt(5, end.getCdendereco());
					sqlPrep.execute();
				}catch(Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
			}

			public void deletarEndereco(Endereco end) throws Exception{
				try{
					String sql = "DELETE FROM endereco WHERE cdendereco=? ";
					PreparedStatement sqlPrep = (PreparedStatement) Conexao.conectar().prepareStatement(sql);
					sqlPrep.setInt(1, end.getCdendereco());
					sqlPrep.execute();
				} catch (SQLException e){
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
			}
			
			public List<Object> buscarTodos() throws SQLException, Exception{
				List<Object> endereco = new ArrayList<Object>();
				try {
					String sql = "SELECT * FROM endereco";
					java.sql.Statement state = Conexao.conectar().createStatement();
					ResultSet rs = state.executeQuery(sql);
					
					while (rs.next())
					{//retorno do banco sempre é string. Independente se for outro tipo des dado
						Object[] linha = {rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)};
						endereco.add(linha);
					}
					state.close();
					
				} catch (Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
				return endereco;
			}
			
			public int retornarProximoCodigoEndereco() throws Exception {
				try{
					String sql ="SELECT MAX(cdendereco)+1 AS cdendereco FROM endereco ";
					PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
					ResultSet rs = sqlPrep.executeQuery();
					if (rs.next()){
						return rs.getInt("cdendereco");
					}else{
						return 1;
					}
				} catch(Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
					return 1;
				}
			}
		}
