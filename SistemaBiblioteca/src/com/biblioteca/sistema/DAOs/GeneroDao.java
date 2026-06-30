package br.edu.ifcvideira.DAOs;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;
import br.edu.ifcvideira.beans.Genero;

import br.edu.ifcvideira.utils.Conexao;

public class GeneroDao { ///////////NÃO TERMINADO//////////////////////
				public void cadastrarGenero(Genero gen) throws SQLException, Exception{
					try{//se atntar aq, montar certo e executar certo ///////ARRUMAR ISSO AQUI URGENTE(3 TABELAS APENAS)
						String sql = "INSERT INTO genero (descricaogen, nmgenero, faixaetaria, subgen) VALUES (?,?,?,?)";
						java.sql.PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
						sqlPrep.setString(1, gen.getDescricaogen());
						sqlPrep.setString(2, gen.getNmgenero());
						sqlPrep.setInt(3, gen.getFaixaetaria());
						sqlPrep.setString(4, gen.getSubgen());
						sqlPrep.execute();
						
					} catch(SQLException e) {
						JOptionPane.showMessageDialog(null,e.getMessage());
						
					} catch(Exception e) {
						JOptionPane.showMessageDialog(null,e.getMessage());
					}
				}

				public void alterarGenero(Genero gen) throws Exception {
					try{
						String sql = "UPDATE genero SET descricaogen=?, nmgenero=?, faixaetaria=?, subgen=? WHERE cdgenero=?";
						PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
						sqlPrep.setString(1, gen.getDescricaogen());
						sqlPrep.setString(2, gen.getNmgenero());
						sqlPrep.setInt(3, gen.getFaixaetaria());
						sqlPrep.setString(4, gen.getSubgen());
						sqlPrep.setInt(5, gen.getCdgenero());
						sqlPrep.execute();
					}catch(Exception e) {
						JOptionPane.showMessageDialog(null, e.getMessage());
					}
				}

				public void deletarGenero(Genero gen) throws Exception{
					try{
						String sql = "DELETE FROM genero WHERE cdgenero=? ";
						PreparedStatement sqlPrep = (PreparedStatement) Conexao.conectar().prepareStatement(sql);
						sqlPrep.setInt(1, gen.getCdgenero());
						sqlPrep.execute();
					} catch (SQLException e){
						JOptionPane.showMessageDialog(null, e.getMessage());
					}
				}
				
				public List<Object> buscarTodos() throws SQLException, Exception{
					List<Object> genero = new ArrayList<Object>();
					try {
						String sql = "SELECT * FROM genero";
						java.sql.Statement state = Conexao.conectar().createStatement();
						ResultSet rs = state.executeQuery(sql);
						
						while (rs.next())
						{//retorno do banco sempre é string. Independente se for outro tipo des dado
							Object[] linha = {rs.getString(1), rs.getString(3), rs.getString(5), rs.getString(4), rs.getString(2)};
							genero.add(linha);
						}
						state.close();
						
					} catch (Exception e) {
						JOptionPane.showMessageDialog(null, e.getMessage());
					}
					return genero;
				}
				
				public int retornarProximoCodigoGenero() throws Exception {
					try{
						String sql ="SELECT MAX(cdgenero)+1 AS cdgenero FROM genero ";
						PreparedStatement sqlPrep = Conexao.conectar().prepareStatement(sql);
						ResultSet rs = sqlPrep.executeQuery();
						if (rs.next()){
							return rs.getInt("cdgenero");
						}else{
							return 1;
						}
					} catch(Exception e) {
						JOptionPane.showMessageDialog(null, e.getMessage());
						return 1;
					}
				}
			}
