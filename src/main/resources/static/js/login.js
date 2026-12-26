function showFriendsList() {
    if (!login)
        showLogin();
    return;
    document.getElementById("div-invite-friend").style.visibility = "visible";
    document.getElementById("div-login").style.visibility = "hidden";
    document.getElementById("div-cadastro").style.visibility = "hidden";

}

function showCadastro() {
    document.getElementById("div-cadastro").style.visibility = "visible";
}

function showLogin() {
    document.getElementById("div-login").style.visibility = "visible";
    document.getElementById("div-cadastro").style.visibility = "hidden";
}

function login() {
    let local = "";
    let chave = "";
    let registro = {
        login: document.getElementById("idLogin").value,
        senha: document.getElementById("idSenha").value
    };
    
    try {
        local = "http://localhost:8080/login";
        if (!registro.senha || !registro.login) {
            throw new Error("Senha ou login inválidos!");
        }
    } catch (erro) {
        alert(erro);
        return "";
    }
    fetch(local, {
        method: 'POST',
        headers: {
            "Content-Type": "application/json",
            "X-API-Key": chave
        },
        body: JSON.stringify(registro) //envia dados para a API
    })
            .then(response => {
                if(response.ok){
                    document.getElementById("idEscrever").removeAttribute("hidden");
                    mostrarMensagens();
                }
            
                return response.text();
            })
            .then(s => {
                document.getElementById("idDiv").innerHTML = ("Login : " + s);
            })
            .catch(error => {
                document.getElementById("idDiv").innerHTML = ("Erro ao realizar login:" + error);
            });
}