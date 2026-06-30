package br.edu.ifcvideira.DAOs;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import br.edu.ifcvideira.beans.Livro;

import br.edu.ifcvideira.utils.Conexao;

public class LivroDao { ///////////NÃO TERMINADO//////////////////////
				public void cadastrarLivro(Livro liv) throws SQLException, Exception{
					try{//se atntar aq, montar certo e executar certo ///////ARRUMAR ISSO AQUI URGENTE(3 TABELAS APENAS)
						String sql = "INSERT INTO livro (titulolivro, cdautor, cdgenero, anolivro) VALUES (?,?,?,?)";
						java.sql.PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
						sqlPrep.setString(1, liv.getTitulolivro());
						sqlPrep.setInt(2, liv.getCdautor());
						sqlPrep.setInt(3, liv.getCdgenero());
						sqlPrep.setInt(4, liv.getAnolivro());
						sqlPrep.execute();
						
					} catch(SQLException e) {
						JOptionPane.showMessageDialog(null,e.getMessage());
						
					} catch(Exception e) {
						JOptionPane.showMessageDialog(null,e.getMessage());
					}
				}

				public void alterarLivro(Livro liv) throws Exception {
					try{
						String sql = "UPDATE livro SET titulolivro=?, cdautor=?, cdgenero=?, anolivro=? WHERE cdlivro=?";
						PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
						sqlPrep.setString(1, liv.getTitulolivro());
						sqlPrep.setInt(2, liv.getCdautor());
						sqlPrep.setInt(3, liv.getCdgenero());
						sqlPrep.setInt(4, liv.getAnolivro());
						sqlPrep.setInt(5, liv.getCdlivro());
						sqlPrep.execute();
					}catch(Exception e) {
						JOptionPane.showMessageDialog(null, e.getMessage());
					}
				}

				public void deletarLivro(Livro liv) throws Exception{
					try{
						String sql = "DELETE FROM livro WHERE cdlivro=? ";
						PreparedStatement sqlPrep = (PreparedStatement) Conexao.conectar().prepareStatement(sql);
						sqlPrep.setInt(1, liv.getCdlivro());
						sqlPrep.execute();
					} catch (SQLException e){
						JOptionPane.showMessageDialog(null, e.getMessage());
					}
				}
				
				public List<Object> buscarTodos() throws SQLException, Exception{
					List<Object> livro = new ArrayList<Object>();
					try {
						String sql = "SELECT * FROM livro";
						java.sql.Statement state = Conexao.conectar().createStatement();
						ResultSet rs = state.executeQuery(sql);
						
						while (rs.next())
						{//retorno do banco sempre é string. Independente se for outro tipo des dado
							Object[] linha = {rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5)};
							livro.add(linha);
						}
						state.close();
						
					} catch (Exception e) {
						JOptionPane.showMessageDialog(null, e.getMessage());
					}
					return livro;
				}
				
				public int retornarProximoCodigoLivro() throws Exception {
					try{
						String sql ="SELECT MAX(cdlivro)+1 AS cdlivro FROM livro";
						PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
						ResultSet rs = sqlPrep.executeQuery();
						if (rs.next()){
							return rs.getInt("cdlivro");
						}else{
							return 1;
						}
					} catch(Exception e) {
						JOptionPane.showMessageDialog(null, e.getMessage());
						return 1;
					}
				}
			}
