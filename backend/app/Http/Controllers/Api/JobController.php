<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\Job;
use Illuminate\Http\Request;

class JobController extends Controller
{
    public function index(Request $request)
    {
        $query = Job::query();

        if ($request->has('search') && $request->search) {
            $search = $request->search;
            $query->where(function ($q) use ($search) {
                $q->where('title', 'like', "%{$search}%")
                  ->orWhere('company', 'like', "%{$search}%")
                  ->orWhere('description', 'like', "%{$search}%");
            });
        }

        if ($request->has('location') && $request->location) {
            $query->where('location', 'like', "%{$request->location}%");
        }

        if ($request->has('type') && $request->type) {
            $query->where('type', $request->type);
        }

        $jobs = $query->orderBy('posted_date', 'desc')->get();

        return response()->json($jobs->map(function ($job) {
            return [
                'id' => $job->id,
                'title' => $job->title,
                'company' => $job->company,
                'location' => $job->location,
                'description' => $job->description,
                'salary' => $job->salary,
                'type' => $job->type,
                'requirements' => $job->requirements,
                'postedDate' => $job->posted_date->format('Y-m-d'),
                'deadline' => $job->deadline ? $job->deadline->format('Y-m-d') : null,
            ];
        }));
    }

    public function show($id)
    {
        $job = Job::findOrFail($id);

        return response()->json([
            'id' => $job->id,
            'title' => $job->title,
            'company' => $job->company,
            'location' => $job->location,
            'description' => $job->description,
            'salary' => $job->salary,
            'type' => $job->type,
            'requirements' => $job->requirements,
            'postedDate' => $job->posted_date->format('Y-m-d'),
            'deadline' => $job->deadline ? $job->deadline->format('Y-m-d') : null,
        ]);
    }
}

