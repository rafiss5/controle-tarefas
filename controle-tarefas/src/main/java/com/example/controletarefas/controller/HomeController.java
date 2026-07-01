package com.example.controletarefas.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> home() {
        String html = """
                <!DOCTYPE html>
                <html lang="pt-br">
                <head>
                    <meta charset="UTF-8">
                    <title>API Controle de Tarefas</title>
                    <style>
                        body {
                            font-family: Arial, sans-serif;
                            background: #f4f6f8;
                            margin: 0;
                            padding: 40px;
                            color: #222;
                        }

                        .container {
                            max-width: 850px;
                            margin: auto;
                            background: white;
                            padding: 30px;
                            border-radius: 8px;
                            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
                        }

                        h1 {
                            color: #1f4e79;
                            margin-top: 0;
                        }

                        .status {
                            background: #e8f5e9;
                            color: #1b5e20;
                            padding: 12px;
                            border-radius: 6px;
                            margin-bottom: 20px;
                            font-weight: bold;
                        }

                        table {
                            width: 100%;
                            border-collapse: collapse;
                            margin-top: 20px;
                        }

                        th, td {
                            border: 1px solid #ddd;
                            padding: 12px;
                            text-align: left;
                        }

                        th {
                            background: #1f4e79;
                            color: white;
                        }

                        code {
                            background: #eee;
                            padding: 3px 6px;
                            border-radius: 4px;
                        }
                    </style>
                </head>
                <body>
                    <div class="container">
                        <h1>API Controle de Tarefas</h1>

                        <div class="status">
                            API funcionando corretamente!
                        </div>

                        <p>
                            Este projeto e uma API REST feita com Spring Boot para gerenciar tarefas.
                        </p>

                        <h2>Endpoints disponiveis</h2>

                        <table>
                            <tr>
                                <th>Metodo</th>
                                <th>Rota</th>
                                <th>Funcao</th>
                            </tr>
                            <tr>
                                <td>GET</td>
                                <td><code>/tarefas</code></td>
                                <td>Listar tarefas</td>
                            </tr>
                            <tr>
                                <td>POST</td>
                                <td><code>/tarefas</code></td>
                                <td>Cadastrar tarefa</td>
                            </tr>
                            <tr>
                                <td>GET</td>
                                <td><code>/tarefas/{id}</code></td>
                                <td>Buscar tarefa por ID</td>
                            </tr>
                            <tr>
                                <td>PUT</td>
                                <td><code>/tarefas/{id}</code></td>
                                <td>Atualizar tarefa</td>
                            </tr>
                            <tr>
                                <td>DELETE</td>
                                <td><code>/tarefas/{id}</code></td>
                                <td>Remover tarefa</td>
                            </tr>
                        </table>

                        <h2>Login da API</h2>

                        <p>
                            Usuario: <code>admin</code><br>
                            Senha: <code>123</code>
                        </p>
                    </div>
                </body>
                </html>
                """;

        return ResponseEntity.ok(html);
    }
}