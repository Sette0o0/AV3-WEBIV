package com.autobots.automanager;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.autobots.automanager.entitades.*;
import com.autobots.automanager.enumeracoes.PerfilUsuario;
import com.autobots.automanager.enumeracoes.TipoDocumento;
import com.autobots.automanager.enumeracoes.TipoVeiculo;
import com.autobots.automanager.repositorios.RepositorioEmpresa;

@SpringBootApplication
public class AutomanagerApplication implements CommandLineRunner {

	@Autowired
	private RepositorioEmpresa repositorioEmpresa;

	public static void main(String[] args) {
		SpringApplication.run(AutomanagerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Empresa empresa = new Empresa();
		empresa.setRazaoSocial("Car service toyota ltda");
		empresa.setNomeFantasia("Car service manutenção veicular");
		empresa.setCadastro(new Date());

		Endereco enderecoEmpresa = new Endereco();
		enderecoEmpresa.setEstado("São Paulo");
		enderecoEmpresa.setCidade("São Paulo");
		enderecoEmpresa.setBairro("Centro");
		enderecoEmpresa.setRua("Av. São João");
		enderecoEmpresa.setNumero("00");
		enderecoEmpresa.setCodigoPostal("01035-000");
		empresa.setEndereco(enderecoEmpresa);

		Telefone telefoneEmpresa = new Telefone();
		telefoneEmpresa.setDdd("011");
		telefoneEmpresa.setNumero("986454527");
		empresa.getTelefones().add(telefoneEmpresa);

		Usuario admin = new Usuario();
		admin.setNome("Administrador do Sistema");
		admin.setNomeSocial("Admin");
		admin.getPerfis().add(PerfilUsuario.ROLE_ADMINISTRADOR);

		CredencialUsuarioSenha credAdmin = new CredencialUsuarioSenha();
		credAdmin.setInativo(false);
		credAdmin.setNomeUsuario("admin");
		credAdmin.setSenha("admin123");
		credAdmin.setCriacao(new Date());
		credAdmin.setUltimoAcesso(new Date());
		admin.getCredenciais().add(credAdmin);
		empresa.getUsuarios().add(admin);

		Usuario gerente = new Usuario();
		gerente.setNome("Maria Gerente");
		gerente.setNomeSocial("Maria");
		gerente.getPerfis().add(PerfilUsuario.ROLE_GERENTE);

		CredencialUsuarioSenha credGerente = new CredencialUsuarioSenha();
		credGerente.setInativo(false);
		credGerente.setNomeUsuario("gerente");
		credGerente.setSenha("gerente123");
		credGerente.setCriacao(new Date());
		credGerente.setUltimoAcesso(new Date());
		gerente.getCredenciais().add(credGerente);
		empresa.getUsuarios().add(gerente);

		Usuario funcionario = new Usuario();
		funcionario.setNome("Pedro Alcântara de Bragança e Bourbon");
		funcionario.setNomeSocial("Dom Pedro");
		funcionario.getPerfis().add(PerfilUsuario.ROLE_VENDEDOR);

		Email emailFuncionario = new Email();
		emailFuncionario.setEndereco("a@a.com");
		funcionario.getEmails().add(emailFuncionario);

		Endereco enderecoFuncionario = new Endereco();
		enderecoFuncionario.setEstado("São Paulo");
		enderecoFuncionario.setCidade("São Paulo");
		enderecoFuncionario.setBairro("Jardins");
		enderecoFuncionario.setRua("Av. São Gabriel");
		enderecoFuncionario.setNumero("00");
		enderecoFuncionario.setCodigoPostal("01435-001");
		funcionario.setEndereco(enderecoFuncionario);

		Telefone telefoneFuncionario = new Telefone();
		telefoneFuncionario.setDdd("011");
		telefoneFuncionario.setNumero("9854633728");
		funcionario.getTelefones().add(telefoneFuncionario);

		Documento cpf = new Documento();
		cpf.setDataEmissao(new Date());
		cpf.setNumero("856473819229");
		cpf.setTipo(TipoDocumento.CPF);
		funcionario.getDocumentos().add(cpf);

		CredencialUsuarioSenha credencialFuncionario = new CredencialUsuarioSenha();
		credencialFuncionario.setInativo(false);
		credencialFuncionario.setNomeUsuario("vendedor");
		credencialFuncionario.setSenha("vendedor123");
		credencialFuncionario.setCriacao(new Date());
		credencialFuncionario.setUltimoAcesso(new Date());
		funcionario.getCredenciais().add(credencialFuncionario);
		empresa.getUsuarios().add(funcionario);

		Usuario cliente = new Usuario();
		cliente.setNome("Pedro Alcântara de Bragança e Bourbon");
		cliente.setNomeSocial("Dom pedro cliente");
		cliente.getPerfis().add(PerfilUsuario.ROLE_CLIENTE);

		Email emailCliente = new Email();
		emailCliente.setEndereco("c@c.com");
		cliente.getEmails().add(emailCliente);

		Documento cpfCliente = new Documento();
		cpfCliente.setDataEmissao(new Date());
		cpfCliente.setNumero("12584698533");
		cpfCliente.setTipo(TipoDocumento.CPF);
		cliente.getDocumentos().add(cpfCliente);

		CredencialUsuarioSenha credencialCliente = new CredencialUsuarioSenha();
		credencialCliente.setInativo(false);
		credencialCliente.setNomeUsuario("cliente");
		credencialCliente.setSenha("cliente123");
		credencialCliente.setCriacao(new Date());
		credencialCliente.setUltimoAcesso(new Date());
		cliente.getCredenciais().add(credencialCliente);

		Endereco enderecoCliente = new Endereco();
		enderecoCliente.setEstado("São Paulo");
		enderecoCliente.setCidade("São José dos Campos");
		enderecoCliente.setBairro("Centro");
		enderecoCliente.setRua("Av. Dr. Nelson D'Ávila");
		enderecoCliente.setNumero("00");
		enderecoCliente.setCodigoPostal("12245-070");
		cliente.setEndereco(enderecoCliente);
		empresa.getUsuarios().add(cliente);

		Mercadoria rodaLigaLeve = new Mercadoria();
		rodaLigaLeve.setCadastro(new Date());
		rodaLigaLeve.setFabricao(new Date());
		rodaLigaLeve.setNome("Roda de liga leve modelo toyota etios");
		rodaLigaLeve.setValidade(new Date());
		rodaLigaLeve.setQuantidade(30);
		rodaLigaLeve.setValor(300.0);
		rodaLigaLeve.setDescricao("Roda de liga leve original de fábrica da toyota para modelos do tipo hatch");
		empresa.getMercadorias().add(rodaLigaLeve);

		Servico trocaRodas = new Servico();
		trocaRodas.setDescricao("Troca das rodas do carro por novas");
		trocaRodas.setNome("Troca de rodas");
		trocaRodas.setValor(50);
		empresa.getServicos().add(trocaRodas);

		Servico alinhamento = new Servico();
		alinhamento.setDescricao("Alinhamento das rodas do carro");
		alinhamento.setNome("Alinhamento de rodas");
		alinhamento.setValor(50);
		empresa.getServicos().add(alinhamento);

		Veiculo veiculo = new Veiculo();
		veiculo.setPlaca("ABC-0000");
		veiculo.setModelo("corolla-cross");
		veiculo.setTipo(TipoVeiculo.SUV);
		veiculo.setProprietario(cliente);
		cliente.getVeiculos().add(veiculo);

		Venda venda = new Venda();
		venda.setCadastro(new Date());
		venda.setCliente(cliente);
		venda.getMercadorias().add(rodaLigaLeve);
		venda.setIdentificacao("1234698745");
		venda.setFuncionario(funcionario);
		venda.getServicos().add(trocaRodas);
		venda.getServicos().add(alinhamento);
		venda.setVeiculo(veiculo);
		veiculo.getVendas().add(venda);
		empresa.getVendas().add(venda);

		repositorioEmpresa.save(empresa);

		Mercadoria rodaLigaLeve2 = new Mercadoria();
		rodaLigaLeve2.setCadastro(new Date());
		rodaLigaLeve2.setFabricao(new Date());
		rodaLigaLeve2.setNome("Roda de liga leve modelo toyota hilux");
		rodaLigaLeve2.setValidade(new Date());
		rodaLigaLeve2.setQuantidade(20);
		rodaLigaLeve2.setValor(350.0);
		rodaLigaLeve2.setDescricao("Roda de liga leve para picapes");
		empresa.getMercadorias().add(rodaLigaLeve2);

		Servico balanceamento = new Servico();
		balanceamento.setDescricao("Balanceamento das rodas do carro");
		balanceamento.setNome("Balanceamento de rodas");
		balanceamento.setValor(30);
		empresa.getServicos().add(balanceamento);

		Veiculo veiculo2 = new Veiculo();
		veiculo2.setPlaca("DEF-1111");
		veiculo2.setModelo("hilux");
		veiculo2.setTipo(TipoVeiculo.PICKUP);
		veiculo2.setProprietario(cliente);
		cliente.getVeiculos().add(veiculo2);

		Venda venda2 = new Venda();
		venda2.setCadastro(new Date());
		venda2.setCliente(cliente);
		venda2.getMercadorias().add(rodaLigaLeve2);
		venda2.setIdentificacao("1234698749");
		venda2.setFuncionario(funcionario);
		venda2.getServicos().add(balanceamento);
		venda2.setVeiculo(veiculo2);
		veiculo2.getVendas().add(venda2);
		empresa.getVendas().add(venda2);

		repositorioEmpresa.save(empresa);
	}
}
