# EasyWay — backend do MVP

API Java 21 e Spring Boot 3.5.7 para o aplicativo React Native da Feira dos Importados.
Este pacote é uma versão independente. Abra esta pasta separadamente do projeto anterior para evitar controllers duplicados.

## Iniciar sem MySQL

O perfil padrão é `demo`. Ele usa H2 em memória com cinco barracas e dez produtos fictícios.
As coordenadas, o desenho e as distâncias são demonstrativos. Os dados desaparecem quando o processo encerra.

Se recebeu `easyway.jar`, no Windows execute `iniciar-demo.cmd` ou, no terminal desta pasta, rode

```sh
java -jar easyway.jar --spring.profiles.active=demo
```

Para compilar a partir do código no Windows

```bat
mvnw.cmd clean verify
mvnw.cmd spring-boot:run
```

No Linux ou Git Bash

```sh
./mvnw clean verify
./mvnw spring-boot:run
```

A primeira compilação baixa Maven e dependências e exige internet. No VS Code também é possível executar `EasywayApplication` com Java 21 configurado.

## Testar a API

Abra http://localhost:8080/api/barracas no computador onde o backend está rodando.

| Método | Caminho | Resultado |
| --- | --- | --- |
| GET | `/api/barracas` | Lista barracas |
| GET | `/api/barracas?busca=fone` | Pesquisa por nome da barraca ou do produto, sem distinguir maiúsculas |
| GET | `/api/barracas/1` | Detalhes, produtos e categorias |
| GET | `/api/mapa` | Coordenadas locais dos pontos e conexões |
| GET | `/api/entradas` | Entradas selecionáveis |
| GET | `/api/entradas/proxima?latitude=-15.8&longitude=-47.9` | Entrada mais próxima em linha reta |
| GET | `/api/rotas?origemId=1&barracaId=1` | Rota de 100 metros e aproximadamente 100 segundos no exemplo |

`/api/barracas` devolve lista. O detalhe devolve um objeto com `barraca`, `produtos` e `categorias`.
As respostas de erro usam ProblemDetail com `status` e `detail`. Uma busca sem resultado retorna lista vazia com 200.

## Banco MySQL ou MariaDB

1. Inicie o servidor do banco e confira porta, usuário e senha.
2. Se o banco ainda não existe, execute `banco/01-original.sql`.
3. Execute `banco/02-adicionar-mapa.sql` uma única vez no banco original. Ele acrescenta tabelas e uma coluna sem apagar as barracas existentes. Uma segunda execução do ALTER gera erro de coluna existente. Faça backup antes de aplicar em um banco com dados importantes.
4. Cadastre pontos e conexões reais. Atualize `barracas.ponto_mapa_id` com o ponto de acesso de cada barraca. Barracas antigas continuam consultáveis e retornam 422 ao pedir rota até receber esse vínculo.
5. Configure as variáveis do ambiente.

```text
DB_URL=jdbc:mysql://localhost:3306/easyway_db
DB_USER=root
DB_PASSWORD=sua_senha
```

Para MariaDB, use `jdbc:mariadb://localhost:3306/easyway_db`. Os dois drivers estão incluídos.

Execute explicitamente o perfil MySQL

```sh
java -jar easyway.jar --spring.profiles.active=mysql
```

No VS Code, defina `SPRING_PROFILES_ACTIVE=mysql` no ambiente de execução ou configure o argumento correspondente. Sem isso, a aplicação usa demo.
O perfil mysql não cria tabelas nem insere dados. O SQL original mantém `preco` em `produtos`, portanto o valor ainda é compartilhado pelas barracas que oferecem esse produto. Alterar para preço por barraca requer uma migração própria.
Os horários e as contas do SQL original estão preservados, mas esta API pública do mapa não oferece gerenciamento de usuários, autenticação ou endpoints administrativos.

## Contrato do mapa e geolocalização

Os campos `x` e `y` são posições em um desenho local. Use a mesma escala para renderizar o mapa no aplicativo. O mapa fictício usa uma área de 100 por 100 unidades. Ao substituir o desenho, cadastre suas dimensões e seus pontos coerentemente.
`latitude` e `longitude` são coordenadas geográficas. Não passe x/y para um componente que espera latitude/longitude.
O aplicativo solicita permissão, lê a localização e consulta a entrada próxima. O usuário deve confirmar a entrada. A distância retornada é em linha reta e não representa uma rota externa caminhável.
O backend não obtém a posição do aparelho nem rastreia o usuário. A localização interna precisa de testes na feira. A seleção manual da entrada funciona sem permissão de localização.
Dijkstra soma as distâncias dos corredores cadastrados. Tempo estimado = distância / velocidade, arredondado para cima. Configure `easyway.velocidade-metros-segundo`, positiva, para ajustar a hipótese de 1 m/s.
As conexões bidirecionais são utilizáveis na ida e na volta. Trechos de sentido único devem ter `bidirecional=false`. Cadastre cada par uma vez quando bidirecional.

## React Native

No celular físico, `localhost` aponta para o próprio celular. Use o endereço IP do computador na mesma rede ou a URL HTTPS do backend hospedado.
O acesso local pode exigir liberação da porta 8080 no firewall e configuração de HTTP no build Android. Para distribuição, use HTTPS.

```javascript
const API_URL = 'http://IP_DO_COMPUTADOR:8080';

export async function buscarBarracas(busca = '') {
  const resposta = await fetch(
    `${API_URL}/api/barracas?busca=${encodeURIComponent(busca)}`
  );
  if (!resposta.ok) throw new Error('Falha ao consultar barracas');
  return resposta.json();
}
```

Este pacote não inclui as telas, pois o código React Native não foi enviado. A integração efetiva depende de ajustar as chamadas nas telas existentes. CORS de navegador só precisa ser configurado caso vocês também executem uma versão web.

## Organização

`model` mapeia o banco. `repository` realiza as consultas. `service` reúne busca e cálculo de caminho. `dto` define JSON de resposta. `controller` publica endpoints. `exception` trata erros previstos.

## Entrega e limites

O MVP implementa consulta de barracas, busca por produto, detalhes, categorias, mapa, entradas e rotas. O conteúdo real da feira precisa ser fornecido pela equipe. Confira TESTES.md para o que foi executado neste ambiente. A conexão ao seu MySQL e o aplicativo no seu celular exigem validação local.
