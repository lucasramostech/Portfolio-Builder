// Função que organiza as info base
function mostrarResultado(resposta) {

    const resultadoDiv = document.querySelector("#resultado-texto-1");
    const benchmark = resposta?.benchmark;
    const formatarMoeda = valor => Number(valor).toLocaleString("pt-BR", {
        style: "currency",
        currency: "BRL"
    });

    resultadoDiv.innerHTML = `
        <h2>Capital Final: ${formatarMoeda(resposta.capitalTotal)}</h2>
        <p>Total Investido: ${formatarMoeda(resposta.totalInvestido)}</p>
        <p>Multiplicador de Capital: ${resposta.multiplicadorCapital.toFixed(2)}x</p>
        ${benchmark ? `
            <div class="benchmark-result">
                <h3>Benchmark ${benchmark.ticker}</h3>
                <p>Capital Final: ${formatarMoeda(benchmark.capitalTotal)}</p>
                <p>Total Investido: ${formatarMoeda(benchmark.totalInvestido)}</p>
                <p>Multiplicador: ${Number(benchmark.multiplicadorCapital).toFixed(2)}x</p>
            </div>
        ` : ""}
    `;
}
