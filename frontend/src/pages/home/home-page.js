
import { html, LitElement } from 'lit';
import { PageController } from '@open-cells/page-controller';
import '../../components/account-card.js';

export class HomePage extends LitElement {

  pageController = new PageController(this);

  createRenderRoot() {
    return this;
  }

  render() {
    return html`
      <div class="hero">
        <p class="pretitle">OPEN CELLS BLANK APP</p>
        <h1>Build something remarkable</h1>
        <p>
          A minimal yet powerful scaffold to start your
          next web application with the Open Cells framework.
        </p>
      </div>

      <div class="features">
        <div class="feature">
          <div class="feature-icon">🧩</div>
          <div class="feature-text">
            <strong>Web Components</strong>
            <span>Built with LitElement &amp; standards</span>
          </div>
        </div>

        <div class="feature">
          <div class="feature-icon">🎨</div>
          <div class="feature-text">
            <strong>Customisable</strong>
            <span>CSS custom properties throughout</span>
          </div>
        </div>

        <div class="feature">
          <div class="feature-icon">⚡</div>
          <div class="feature-text">
            <strong>Fast Routing</strong>
            <span>Client-side navigation with lazy loading</span>
          </div>
        </div>

        <button class="btn"
          @click=${() => this.pageController.navigate('second')}>
          Continue exploring
        </button>

        <account-card
          saldo="5000"
          numeroCuenta="1000000001"></account-card>
      </div>
    `;
  }
}

customElements.define('home-page', HomePage);
