package com.cleandesk.home;

import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

final class CleanDeskWebChromeClient extends WebChromeClient {
    private final MainActivity activity;

    CleanDeskWebChromeClient(MainActivity activity) {
        this.activity = activity;
    }

    @Override
    public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback, WebChromeClient.FileChooserParams params) {
        return activity.showFileChooser(callback, params);
    }
}
