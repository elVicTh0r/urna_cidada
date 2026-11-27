# Urna Cidadã
Simulador educativo, apartidário, em Java 17+, Swing e Cloud Firestore. Não é uma urna oficial. Candidatos e grupos fictícios.

## Executar no VS Code (Windows)
Instale JDK 17 ou 21, Maven e Extension Pack for Java. Abra esta pasta no VS Code. No terminal:
```powershell
mvn compile exec:java
```
O modo padrão é local, em memória: os votos desaparecem ao fechar o programa.

## Firebase
1. Em https://console.firebase.google.com/ crie um projeto e um banco Cloud Firestore (modo nativo, produção).
2. Nas configurações do projeto, Contas de serviço, gere uma chave privada para uma conta autorizada a acessar o Firestore. Guarde fora do repositório. Não envie a chave a terceiros.
3. No PowerShell, ajuste o caminho e execute:
```powershell
$env:GOOGLE_APPLICATION_CREDENTIALS = 'C:\segredos\firebase.json'
mvn compile exec:java '-Dexec.args=--firebase'
```
Use um projeto dedicado à demonstração; o SDK Admin ignora regras de segurança do cliente e depende de IAM. Não abra regras públicas. A coleção `votos` é criada na primeira votação. Não são coletados nomes de eleitores. O simulador não oferece garantias de segurança de uma eleição real.

## Uso
Clique em Candidatos para ver a lista. Digite 10101 ou 20202 para vereador; 10 ou 20 para prefeito. Número completo desconhecido gera voto nulo. Branco seleciona voto em branco; Corrige limpa a seleção. Confirme ambos os cargos. A gravação ocorre ao final, em lote; em caso de erro, confirme novamente. Novo eleitor inicia outra votação. Apuração exibe totais acumulados.

## Testes
Teste de lógica executado com javac 21 e assertions habilitadas: voto incompleto, válido, nulo, branco, reinício e repetição de gravação. A interface foi compilada, mas não executada visualmente; integração Firebase ainda precisa de teste com credenciais reais. Maven não estava instalado no ambiente de criação.

## GitHub
Crie um repositório vazio na sua conta e execute:
```powershell
git init
git add .
git commit -m "Projeto Urna Cidada"
git branch -M main
git remote add origin URL_DO_SEU_REPOSITORIO
git push -u origin main
```
Confira que nenhuma credencial foi incluída antes do commit. Os documentos acadêmicos estão em `docs/`.
