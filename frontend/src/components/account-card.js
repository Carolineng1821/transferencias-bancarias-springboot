import {html, LitElement, css} from "lit";

export class AccountCard extends  LitElement {
  static properties = {
    saldo: {type: Number},
    numeroCuenta: {type: String},
    saldoVisible: {state: true}
  };

  constructor() {
    super();
    this.saldo = 0;
    this.numeroCuenta = '';
    this.saldoVisible = true;
  }

  static styles = css`
  :host{
  display: block;
  }
  .card {
      background: #102b50;
      color: white;
      padding: 24px;
      border-radius: 16px;
      max-width: 380px;
      font-family: Arial, sans-serif;
    }

    h2 {
      font-size: 18px;
      margin-top: 0;
    }

    .saldo {
      font-size: 32px;
      font-weight: bold;
    }

    button {
      background: transparent;
      color: white;
      border: 1px solid white;
      border-radius: 8px;
      padding: 10px 16px;
      cursor: pointer;
    }

    button:hover {
      background: #254a75;
    }
  `;

  cambiarVisibilidad(){
    this.saldoVisible = !this.saldoVisible;
  }

  formatearSaldo() {
    return new Intl.NumberFormat('es-MX', {
      style: 'currency',
      currency: 'MXN'
    }).format(this.saldo);
  }

  render() {
    return html`
    <div class="card">

      <h2>Cuenta bancaria</h2>

      <p>Saldo disponible</p>

      <p class="saldo">
        ${this.saldoVisible ? this.formatearSaldo()
        : '******'}
      </p>

      <p>Cuenta **** ${this.numeroCuenta.slice(-4)}</p>

      <button @click=${this.cambiarVisibilidad}>
        ${this.saldoVisible
        ? 'Ocultar saldo'
        : 'Mostrar saldo'}
      </button>
    </div>
    `;
  }
}

customElements.define('account-card', AccountCard);
