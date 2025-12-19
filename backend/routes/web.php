<?php

use Illuminate\Support\Facades\Route;

Route::get('/', function () {
    return response()->json([
        'message' => 'JobSearch API',
        'version' => '1.0.0',
    ]);
});

