package br.edu.ifcvideira.DAOs;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import br.edu.ifcvideira.beans.Autor;
import br.edu.ifcvideira.utils.Conexao;

public class AutorDao {
		//cliente cl = objeto da classe bean
			public void cadastrarAutor(Autor aut) throws SQLException, Exception{
				try{//se atntar aq, montar certo e executar certo
					String sql = "INSERT INTO autor (nmautor, dataautor, nationautor, biografia) VALUES (?,?,?,?)";
					java.sql.PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
					sqlPrep.setString(1, aut.getNmautor());
					sqlPrep.setString(2, aut.getDataautor());
					sqlPrep.setString(3, aut.getNationautor());
					sqlPrep.setString(4, aut.getBiografia());
					sqlPrep.execute();
					
				} catch(SQLException e) {
					JOptionPane.showMessageDialog(null,e.getMessage());
					
				} catch(Exception e) {
					JOptionPane.showMessageDialog(null,e.getMessage());
				}
			}

			public void alterarAutor(Autor aut) throws Exception {
				try{
					String sql = "UPDATE autor SET nmautor=?, dataautor=?, nationautor=?, biografia=? WHERE cdautor=?";
					PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
					sqlPrep.setString(1, aut.getNmautor());
					sqlPrep.setString(2, aut.getDataautor());
					sqlPrep.setString(3, aut.getNationautor());
					sqlPrep.setString(4, aut.getBiografia());
					sqlPrep.setInt(5, aut.getCdautor());
					sqlPrep.execute();
				}catch(Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
			}

			public void deletarAutor(Autor aut) throws Exception{
				try{
					String sql = "DELETE FROM autor WHERE cdautor=? ";
					PreparedStatement sqlPrep = (PreparedStatement) Conexao.conectar().prepareStatement(sql);
					sqlPrep.setInt(1, aut.getCdautor());
					sqlPrep.execute();
				} catch (SQLException e){
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
			}
			
			public List<Object> buscarTodos() throws SQLException, Exception{
				List<Object> autor = new ArrayList<Object>();
				try {
					String sql = "SELECT * FROM autor";
					java.sql.Statement state = Conexao.conectar().createStatement();
					ResultSet rs = state.executeQuery(sql);
					
					while (rs.next())
					{//retorno do banco sempre é string. Independente se for outro tipo des dado
						Object[] linha = {rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)};
						autor.add(linha);
					}
					state.close();
					
				} catch (Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
				}
				return autor;
			}
			
			public int retornarProximoCodigoAutor() throws Exception {
				try{
					String sql ="SELECT MAX(cdautor)+1 AS cdautor FROM autor ";
					PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
					ResultSet rs = sqlPrep.executeQuery();
					if (rs.next()){
						return rs.getInt("cdautor");
					}else{
						return 1;
					}
				} catch(Exception e) {
					JOptionPane.showMessageDialog(null, e.getMessage());
					return 1;
				}
			}
		}
