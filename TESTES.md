# Verificação do backend

Duas execuções completas dos 18 testes de integração passaram após a preparação do ambiente de testes. Resultado final de cada execução: 18 testes, zero falhas, zero erros.

Verificações realizadas com banco H2 em modo MySQL

- Listagem das cinco barracas.
- Busca por produto sem distinguir maiúsculas.
- Busca por nome com espaços nas extremidades.
- Busca sem resultados.
- Detalhe com produtos e categorias.
- Barraca inexistente.
- Menor caminho com alternativa mais longa.
- Origem igual ao destino.
- Caminho inverso por conexão bidirecional.
- Destino desconectado.
- Respeito ao sentido único.
- Origem inexistente.
- Barraca sem acesso ao mapa.
- Parâmetros ausentes, negativos e com tipo inválido.
- Mapa identificado como demonstração.
- Entrada próxima e distância zero.
- Coordenada fora do intervalo.
- Listagem das entradas.

O JAR foi iniciado em processo independente e sete chamadas HTTP reais foram verificadas, incluindo a rota de 100 metros. A compilação e o empacotamento Maven passaram.

A conexão ao MySQL/MariaDB do usuário, a migração SQL em um servidor real, a integração às telas React Native e a precisão de localização na feira não foram executadas neste ambiente. Precisam de validação local antes da apresentação.

A dependência de teste Mockito usa mock-maker-subclass para permitir execução sem anexar um agente à JVM. Os testes consultam o banco real de demonstração e não substituem repositories por mocks.
