let logado = false;

function showFriendsList() {
    if (!logado){
        showLogin();
        return;
    }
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
        username: document.getElementById("idUsernameLogin").value,
        password: document.getElementById("idPasswordLogin").value,
    };
    
    try {
        local = "http://localhost:8080/auth/login";
        if (!registro.password || !registro.username) {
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
                }            
                return response.text();
            })
            .then(s => {
                document.getElementById("div-login").style.visibility = "hidden";
                document.getElementById("div-cadastro").style.visibility = "hidden";
                logado = true;
                showFriendsList();
            })
            .catch(error => {
                document.getElementById("div-mensagem-login").innerHTML = ("Erro ao realizar login:" + error);
            });
}

function registration() {
    let local = "";
    let chave = "";
    let registro = {
        name: document.getElementById("idName").value,
        username: document.getElementById("idUsername").value,
        password: document.getElementById("idPassword").value,
        birthDate: document.getElementById("idBirthDate").value
        
    };
    
    try {
        local = "http://localhost:8080/auth/registration";
        if (!registro.name || !registro.username || !registro.password || !registro.birthDate) {
            throw new Error("Preencha todos os campos para se cadastrar");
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
                }            
                return response.text();
            })
            .then(s => {
                document.getElementById("div-login").style.visibility = "visible";
                document.getElementById("div-cadastro").style.visibility = "hidden";
                document.getElementById("div-mensagem-login").innerHTML = (s);
            })
            .catch(error => {
                document.getElementById("div-mensagem").innerHTML = (error);
            });
}