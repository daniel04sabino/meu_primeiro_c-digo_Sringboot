<?php
// Configurações do banco
$host = 'localhost:8080';        // ou IP do servidor do banco
$db   = 'db_spotkunai';
$user = 'root';
$pass = '';
$charset = 'utf8mb4';

$dsn = "mysql:host=$host;dbname=$db;charset=$charset";

try {
    // Cria a conexão PDO
    $pdo = new PDO($dsn, $user, $pass);
    
    // Configura o PDO para lançar exceções em erros
    $pdo->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
    
    echo "Conexão realizada com sucesso!";
} catch (PDOException $e) {
    echo "Falha na conexão: " . $e->getMessage();
}
?>