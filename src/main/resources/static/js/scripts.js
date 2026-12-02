document.addEventListener("DOMContentLoaded", () => {
    iniciarCarrossel();
    iniciarOlhinhoDeSenha();
});

function iniciarCarrossel() {
    const container = document.querySelector(".Container");
    const botaoAnterior = document.getElementById("prev");
    const botaoProximo = document.getElementById("next");

    if (!container || !botaoAnterior || !botaoProximo) return;

    const itens = container.querySelectorAll(".item");
    if (itens.length === 0) return;

    let atual = 0;

    function mostrar(indice) {
        itens[atual].classList.remove("active");
        atual = (indice + itens.length) % itens.length;
        itens[atual].classList.add("active");
    }

    botaoProximo.addEventListener("click", () => mostrar(atual + 1));
    botaoAnterior.addEventListener("click", () => mostrar(atual - 1));
}

function iniciarOlhinhoDeSenha() {
    const URL_VISIVEL = "https://img.icons8.com/ios-filled/50/000000/visible.png";
    const URL_OCULTO = "https://img.icons8.com/ios-filled/50/000000/hide.png";

    document.querySelectorAll(".campo-senha").forEach((campo) => {
        const input = campo.querySelector("input");
        const olho = campo.querySelector(".olho");
        if (!input || !olho) return;

        olho.addEventListener("click", () => {
            const escondida = input.type === "password";
            input.type = escondida ? "text" : "password";
            olho.src = escondida ? URL_OCULTO : URL_VISIVEL;
            olho.style.opacity = escondida ? "1" : "0.6";
        });
    });
}