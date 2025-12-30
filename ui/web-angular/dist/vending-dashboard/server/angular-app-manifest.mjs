
export default {
  bootstrap: () => import('./main.server.mjs').then(m => m.default),
  inlineCriticalCss: true,
  baseHref: '/',
  locale: undefined,
  routes: [
  {
    "renderMode": 2,
    "redirectTo": "/dashboard",
    "route": "/"
  },
  {
    "renderMode": 2,
    "preload": [
      "chunk-X2OECY7V.js"
    ],
    "route": "/vending-dashboard"
  },
  {
    "renderMode": 2,
    "preload": [
      "chunk-X2OECY7V.js"
    ],
    "route": "/dashboard"
  },
  {
    "renderMode": 2,
    "route": "/products"
  },
  {
    "renderMode": 2,
    "route": "/create-account"
  },
  {
    "renderMode": 2,
    "route": "/profile"
  },
  {
    "renderMode": 2,
    "route": "/cart"
  },
  {
    "renderMode": 2,
    "redirectTo": "/dashboard",
    "route": "/**"
  }
],
  entryPointToBrowserMapping: undefined,
  assets: {
    'index.csr.html': {size: 1165, hash: '29a66230b06bf8f46b7444885801b44342f15cdffc822d990bfeac1803cc1539', text: () => import('./assets-chunks/index_csr_html.mjs').then(m => m.default)},
    'index.server.html': {size: 1005, hash: '1c5481e88dc3976ae2b0fcfc9981da2218a304447332510dfa6a5b2c3ef7353a', text: () => import('./assets-chunks/index_server_html.mjs').then(m => m.default)},
    'vending-dashboard/index.html': {size: 252, hash: '70fded1a23c1727b8dbdfae3b840cf7bca033e0a34323a24cbab74440942707a', text: () => import('./assets-chunks/vending-dashboard_index_html.mjs').then(m => m.default)},
    'cart/index.html': {size: 14460, hash: '9de0af6c1fa170a242818c3aabbd9f2327c2e74eb6cc6cfbf0f0c1b595ecd332', text: () => import('./assets-chunks/cart_index_html.mjs').then(m => m.default)},
    'products/index.html': {size: 38408, hash: 'afcbfaa75596a6dc35c5668e3d512c944a69c11d2c30c015d1fc6b49981c3050', text: () => import('./assets-chunks/products_index_html.mjs').then(m => m.default)},
    'create-account/index.html': {size: 5091, hash: '01641dba579b414a2aed718108db83cafe8d34bc69a8c2b11cd78f83fbe9e1b5', text: () => import('./assets-chunks/create-account_index_html.mjs').then(m => m.default)},
    'dashboard/index.html': {size: 84835, hash: '1da7aa8fd0e75b565aa1bae26ef907468cfce48a27891a7016fec1292c509908', text: () => import('./assets-chunks/dashboard_index_html.mjs').then(m => m.default)},
    'profile/index.html': {size: 7679, hash: '6c20a7996f90b321fd8a9d005a96039c7a238d70b95f4ab39af7d256a3db0488', text: () => import('./assets-chunks/profile_index_html.mjs').then(m => m.default)},
    'styles-2HTPXADI.css': {size: 360293, hash: '2Aupx4XiLcA', text: () => import('./assets-chunks/styles-2HTPXADI_css.mjs').then(m => m.default)}
  },
};
