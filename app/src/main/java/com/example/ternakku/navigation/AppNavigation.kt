
package com.example.ternakku.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.ternakku.ui.screen.LoginScreen
import com.example.ternakku.ui.screen.RegisterScreen
import com.example.ternakku.ui.screen.DashboardScreen
import com.example.ternakku.ui.screen.HewanScreen
import com.example.ternakku.ui.screen.TambahHewanScreen
import com.example.ternakku.ui.screen.DetailHewanScreen
import com.example.ternakku.ui.screen.EditHewanScreen

import com.example.ternakku.ui.viewmodel.AuthViewModel
import com.example.ternakku.ui.viewmodel.HewanViewModel

object Routes {
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val HEWAN = "hewan"
    const val TAMBAH_HEWAN = "tambah_hewan"

    const val DETAIL_HEWAN = "detail_hewan/{id}"
    const val EDIT_HEWAN = "edit_hewan/{id}"

    fun detailHewan(id: Int) = "detail_hewan/$id"
    fun editHewan(id: Int) = "edit_hewan/$id"
}

@Composable
fun AppNavigation(
    authViewModel: AuthViewModel = viewModel(),
    hewanViewModel: HewanViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        // LOGIN
        composable(Routes.LOGIN) {
            LoginScreen(
                viewModel = authViewModel,
                onRegisterClick = {
                    authViewModel.resetState()
                    navController.navigate(Routes.REGISTER)
                },
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // REGISTER
        composable(Routes.REGISTER) {
            RegisterScreen(
                viewModel = authViewModel,
                onLoginClick = {
                    authViewModel.resetState()
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    navController.popBackStack()
                }
            )
        }

        // DASHBOARD
        composable(Routes.HOME) {
            DashboardScreen(
                authViewModel = authViewModel,
                hewanViewModel = hewanViewModel,
                onOpenHewan = {
                    navController.navigate(Routes.HEWAN)
                },
                onLogout = {
                    authViewModel.logout()

                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        // KATALOG HEWAN
        composable(Routes.HEWAN) {
            HewanScreen(
                viewModel = hewanViewModel,
                onAddClick = {
                    hewanViewModel.resetMessage()
                    navController.navigate(Routes.TAMBAH_HEWAN)
                },
                onDetailClick = { id ->
                    navController.navigate(
                        Routes.detailHewan(id)
                    )
                }
            )
        }

        // TAMBAH HEWAN
        composable(Routes.TAMBAH_HEWAN) {
            TambahHewanScreen(
                viewModel = hewanViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onSaved = {
                    hewanViewModel.getAllHewan()
                    navController.popBackStack()
                }
            )
        }

        // DETAIL HEWAN
        composable(
            route = Routes.DETAIL_HEWAN,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: 0

            DetailHewanScreen(
                id = id,
                viewModel = hewanViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onEditClick = { hewanId ->
                    navController.navigate(
                        Routes.editHewan(hewanId)
                    )
                },
                onDeleteClick = { hewanId ->
                    hewanViewModel.deleteHewan(
                        hewanId,
                        onSuccess = {
                            hewanViewModel.getAllHewan()
                            navController.popBackStack()
                        }
                    )
                }
            )
        }

        // EDIT HEWAN
        composable(
            route = Routes.EDIT_HEWAN,
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                }
            )
        ) { entry ->
            val id = entry.arguments?.getInt("id") ?: 0

            EditHewanScreen(
                id = id,
                viewModel = hewanViewModel,
                onBackClick = {
                    navController.popBackStack()
                },
                onSaved = {
                    hewanViewModel.getAllHewan()
                    navController.popBackStack()
                }
            )
        }
    }
}
