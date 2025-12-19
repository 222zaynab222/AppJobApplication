<?php

namespace App\Http\Controllers\Api;

use App\Http\Controllers\Controller;
use App\Models\JobApplication;
use Illuminate\Http\Request;

class ApplicationController extends Controller
{
    public function index(Request $request)
    {
        $applications = $request->user()->applications()->with('job')->get();

        return response()->json($applications->map(function ($application) {
            return [
                'id' => $application->id,
                'jobId' => $application->job_id,
                'userId' => $application->user_id,
                'status' => $application->status,
                'appliedDate' => $application->applied_date->format('Y-m-d'),
                'coverLetter' => $application->cover_letter,
            ];
        }));
    }

    public function store(Request $request)
    {
        $request->validate([
            'jobId' => 'required|exists:jobs,id',
            'coverLetter' => 'nullable|string',
        ]);

        // Vérifier si l'utilisateur a déjà postulé pour ce poste
        $existingApplication = JobApplication::where('user_id', $request->user()->id)
            ->where('job_id', $request->jobId)
            ->first();

        if ($existingApplication) {
            return response()->json([
                'message' => 'Vous avez déjà postulé pour ce poste',
            ], 400);
        }

        $application = JobApplication::create([
            'job_id' => $request->jobId,
            'user_id' => $request->user()->id,
            'status' => 'pending',
            'applied_date' => now(),
            'cover_letter' => $request->coverLetter,
        ]);

        return response()->json([
            'id' => $application->id,
            'jobId' => $application->job_id,
            'userId' => $application->user_id,
            'status' => $application->status,
            'appliedDate' => $application->applied_date->format('Y-m-d'),
            'coverLetter' => $application->cover_letter,
        ], 201);
    }

    public function show(Request $request, $id)
    {
        $application = JobApplication::where('id', $id)
            ->where('user_id', $request->user()->id)
            ->firstOrFail();

        return response()->json([
            'id' => $application->id,
            'jobId' => $application->job_id,
            'userId' => $application->user_id,
            'status' => $application->status,
            'appliedDate' => $application->applied_date->format('Y-m-d'),
            'coverLetter' => $application->cover_letter,
        ]);
    }
}

