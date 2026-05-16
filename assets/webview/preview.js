// Shilpa-Kala WebView Preview Script
// Bundled via: esbuild assets/webview/preview.js --bundle --outfile=app/src/main/assets/preview.bundle.js --minify

(function () {
    'use strict';

    function initPreview() {
        var imgEl = document.getElementById('preview-image');
        var nameEl = document.getElementById('artisan-name');
        var woodEl = document.getElementById('wood-type');
        var priceEl = document.getElementById('price');
        var badgeEl = document.getElementById('handmade-badge');

        // Receive data from Android via JavaScript interface
        if (window.AndroidBridge) {
            var data = JSON.parse(window.AndroidBridge.getPhotoData());
            if (imgEl && data.photoBase64) {
                imgEl.src = 'data:image/jpeg;base64,' + data.photoBase64;
            }
            if (nameEl) nameEl.textContent = data.artisanName || 'Artisan';
            if (woodEl) woodEl.textContent = data.woodType || '';
            if (priceEl) priceEl.textContent = data.price ? '\u20B9' + data.price : '';
            if (badgeEl) badgeEl.style.display = data.showHandmade ? 'block' : 'none';
        }
    }

    if (document.readyState === 'loading') {
        document.addEventListener('DOMContentLoaded', initPreview);
    } else {
        initPreview();
    }
})();
