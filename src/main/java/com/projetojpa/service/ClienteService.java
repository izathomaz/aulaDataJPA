package com.projetojpa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projetojpa.entity.Cliente;
import com.projetojpa.repository.ClienteRepository;

@Service
public class ClienteService {
	private final ClienteRepository clienteRepository;

	@Autowired
	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	public Cliente nomeCliente(Cliente cliente) {
		return clienteRepository.save(cliente);
	}

	public void excluirCliente(Long id) {
		clienteRepository.deleteById(id);
	}

	public List<Cliente> getAllClientes() {
		return clienteRepository.findAll();
	}

	public Cliente getClientePorId(Long id) {
		return clienteRepository.findById(id).orElse(null);
	}

}
