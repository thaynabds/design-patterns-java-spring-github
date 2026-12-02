(() => {
  const API = '/design-patterns/api';
  let token = null;
  const status = (id, msg) => { document.getElementById(id).textContent = msg; };
  const mostrar = (id) => { document.getElementById(id).hidden = false; };

  async function carregar() {
    const res = await fetch(API + '/customers', { headers: { Authorization: 'Bearer ' + token } });
    const lista = document.getElementById('clientes');
    lista.replaceChildren();
    if (!res.ok) { status('status-cliente', 'Não foi possível carregar a lista (' + res.status + ').'); return; }
    const dados = await res.json();
    const itens = Array.isArray(dados) ? dados : (dados.content || []);
    if (!itens.length) { const li = document.createElement('li'); li.textContent = 'Nenhum cliente ainda. Cadastre o primeiro.'; lista.append(li); return; }
    for (const c of itens) {
      const li = document.createElement('li');
      const strong = document.createElement('strong'); strong.textContent = c.name || 'Cliente';
      li.append(strong, document.createTextNode(' · ' + (c.email || '') + ' · ' + (c.customerType || '')));
      if (c.address) li.append(document.createTextNode(' · ' + (c.address.street || c.address.logradouro || '')));
      lista.append(li);
    }
  }

  document.getElementById('form-login').addEventListener('submit', async (e) => {
    e.preventDefault();
    const f = new FormData(e.target);
    status('status-login', 'Entrando…');
    const res = await fetch(API + '/auth/login', {
      method: 'POST', headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ username: f.get('usuario'), password: f.get('senha') })
    });
    if (!res.ok) { status('status-login', 'Usuário ou senha inválidos.'); return; }
    token = (await res.json()).token;
    status('status-login', 'Dentro da API. Agora cadastre um cliente.');
    mostrar('cadastrar'); mostrar('lista'); carregar();
  });

  document.getElementById('form-cliente').addEventListener('submit', async (e) => {
    e.preventDefault();
    const f = new FormData(e.target);
    const corpo = Object.fromEntries(f.entries());
    status('status-cliente', 'Cadastrando…');
    const res = await fetch(API + '/customers', {
      method: 'POST', headers: { 'Content-Type': 'application/json', Authorization: 'Bearer ' + token },
      body: JSON.stringify(corpo)
    });
    if (res.status === 201 || res.ok) { status('status-cliente', 'Cliente cadastrado.'); e.target.reset(); carregar(); }
    else { status('status-cliente', 'Não foi possível cadastrar (' + res.status + '). Confira os dados, como CEP e documento.'); }
  });

  document.getElementById('atualizar').addEventListener('click', carregar);
})();
